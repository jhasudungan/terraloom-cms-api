package com.jeremiahsihombing.terraloom.terraloomcmsapi.service.implementation;

import com.jeremiahsihombing.terraloom.terraloomcmsapi.entity.User;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.dto.TokenDTO;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.dto.UserDTO;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request.CMSUserLoginRequest;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.response.AuthenticationResponse;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.response.GetCurrentResponse;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.security.CMSAccessToken;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.repository.UserRepository;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.service.AuthenticationService;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
public class AuthenticationServiceImplementation implements AuthenticationService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private CustomUserDetailServiceImplementation userDetailService;

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public AuthenticationResponse loginCMSUser(CMSUserLoginRequest request) {

        Authentication auth = authenticationManager
                .authenticate(
                        new UsernamePasswordAuthenticationToken(
                                request.getUsername(),
                                request.getPassword()
                        )
                );

        UserDetails userDetails = (UserDetails) auth.getPrincipal();
        CMSAccessToken cmsAccessToken = jwtUtil.generateToken(userDetails);

        User user = userRepository
                .findByUsername(request.getUsername()).orElseThrow();

        UserDTO userDTO = new UserDTO(user);
        TokenDTO tokenDTO = new TokenDTO(cmsAccessToken);

        AuthenticationResponse responseData = new AuthenticationResponse();
        responseData.setUser(userDTO);
        responseData.setToken(tokenDTO);

        return responseData;
    }

    @Override
    public GetCurrentResponse getCurrent() {

        String username = getLoggedInUsername();

        User user = userRepository
                .findByUsername(username)
                .orElseThrow();

        UserDTO userDTO = new UserDTO(user);

        GetCurrentResponse responseData = new GetCurrentResponse();
        responseData.setUser(userDTO);

        return responseData;
    }

    @Override
    public String getLoggedInUsername() {
        return SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();
    }

    @Override
    public String getLoggedInRole() {
        return SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getAuthorities()
                .stream()
                .findFirst()
                .map(GrantedAuthority::getAuthority)
                .map(role -> role.startsWith("ROLE_") ? role.substring(5) : role)
                .orElseThrow(); // or throw an exception if you want
    }

}
