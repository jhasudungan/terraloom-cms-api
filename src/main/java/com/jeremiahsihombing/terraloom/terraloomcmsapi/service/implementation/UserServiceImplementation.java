package com.jeremiahsihombing.terraloom.terraloomcmsapi.service.implementation;

import com.jeremiahsihombing.terraloom.terraloomcmsapi.entity.User;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.exception.ConflictException;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.dto.MetadataDTO;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.dto.UserDTO;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request.CreateUpdateUserRequest;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request.GetUserListRequest;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request.UpdatePasswordRequest;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.response.*;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.repository.UserRepository;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.repository.specification.UserSpecification;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.service.AuthenticationService;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.service.UserService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class UserServiceImplementation implements UserService {

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserSpecification userSpecification;

    @Autowired
    private AuthenticationService authenticationService;

    @Override
    public GetUserListResponseData getUserList(GetUserListRequest request) {

        Specification<User> spec = userSpecification.filter(request);
        GetUserListResponseData responseData = new GetUserListResponseData();

        if (request.getIsPaginate()) {

            int realPage = request.getPage()-1;

            if (realPage < 0) {
                realPage = 0;
            }

            Pageable pageable = PageRequest
                    .of(
                            realPage,
                            request.getPerPage()
                    );

            Page<User> users = userRepository.findAll(spec, pageable);

            List<UserDTO> usersDTO = users
                    .stream()
                    .map(UserDTO::new)
                    .toList();

            MetadataDTO metadataDTO = new MetadataDTO();
            metadataDTO.setPage(users.getNumber()+1);
            metadataDTO.setPerPage(request.getPerPage());
            metadataDTO.setTotalData(users.getTotalElements());
            metadataDTO.setTotalPage(users.getTotalPages());

            responseData.setUsers(usersDTO);
            responseData.setMetadata(metadataDTO);

        } else {

            List<User> users = userRepository.findAll(spec);

            List<UserDTO> usersDTO = users
                    .stream()
                    .map(UserDTO::new)
                    .toList();

            MetadataDTO metadataDTO = new MetadataDTO();
            metadataDTO.setPage(1);
            metadataDTO.setPerPage(usersDTO.size());
            metadataDTO.setTotalData(usersDTO.size());
            metadataDTO.setTotalPage(1);

            responseData.setUsers(usersDTO);
            responseData.setMetadata(metadataDTO);
        }

        return responseData;

    }

    @Override
    public GetUserDetailResponseData getUserDetail(Long id) {

        User user = userRepository
                .findById(id)
                .orElseThrow();

        UserDTO userDTO = new UserDTO(user);

        GetUserDetailResponseData responseData = new GetUserDetailResponseData();
        responseData.setUser(userDTO);

        return responseData;
    }

    @Override
    public CreateUpdateUserResponse createUser(CreateUpdateUserRequest request) {

        // validation
        userRepository
                .findByUsername(request.getUsername())
                .ifPresent((user) -> {
                    throw new ConflictException();
                });

        userRepository
                .findByEmail(request.getEmail())
                .ifPresent((user) -> {
                    throw new ConflictException();
                });

        String currentUser = authenticationService
                .getLoggedInUsername();

        String hashedPassword = passwordEncoder
                .encode(request.getPassword());

        User newUser = new User();
        newUser.setEmail(request.getEmail());
        newUser.setDisplayName(request.getDisplayName());
        newUser.setUsername(request.getUsername());
        newUser.setLoginPassword(hashedPassword);
        newUser.setRole("ROLE_USER");

        newUser.setIsActive(true);
        newUser.setCreatedBy(currentUser);
        newUser.setUpdatedBy(currentUser);
        newUser.setCreatedAt(Instant.now());
        newUser.setUpdatedAt(Instant.now());

        newUser = userRepository.save(newUser);

        CreateUpdateUserResponse responseData = new CreateUpdateUserResponse();
        responseData.setUserDTO(new UserDTO(newUser));

        return responseData;

    }

    @Override
    public CreateUpdateUserResponse updateUser(CreateUpdateUserRequest request, Long id) {

        User user = userRepository
                .findById(id)
                .orElseThrow();

        String currentUser = authenticationService
                .getLoggedInUsername();

        // Get current user role
        String currentRole  = authenticationService
                .getLoggedInRole();

        // Update data only available for the user with same username
        // Or for role Admin
        if (!currentUser.equalsIgnoreCase(user.getUsername())
            && !currentRole.equalsIgnoreCase("ADM")) {
            throw new BadCredentialsException("Update request denied");
        }

        if (StringUtils.isNotBlank(request.getUsername())) {

            if (!request.getUsername().equals(user.getUsername())) {

                userRepository
                        .findByUsername(request.getUsername())
                        .ifPresent((anotherUser) -> {
                            throw new ConflictException();
                        });

                user.setUsername(request.getUsername());
            }

        }

        if (StringUtils.isNotBlank(request.getEmail())) {

            if (!request.getEmail().equals(user.getEmail())) {

                userRepository
                        .findByEmail(request.getEmail())
                        .ifPresent((anotherUser) -> {
                            throw new ConflictException();
                        });

                user.setEmail(request.getEmail());
            }

        }

        user.setDisplayName(request.getDisplayName());
        user.setIsActive(request.getIsActive());
        user.setUpdatedBy(currentUser);
        user.setUpdatedAt(Instant.now());

        userRepository.save(user);

        CreateUpdateUserResponse responseData = new CreateUpdateUserResponse();
        responseData.setUserDTO(new UserDTO(user));

        return responseData;

    }

    @Override
    public CreateUpdateUserResponse updatePassword(UpdatePasswordRequest request) {

        String currentUser = authenticationService
                .getLoggedInUsername();

        User user = userRepository
                .findByUsername(currentUser)
                .orElseThrow();

        // validate old password
        if (!passwordEncoder.matches(request.getOldPassword(), user.getLoginPassword())) {
            throw new BadCredentialsException("Old password not matched");
        }

        String hashNewPassword = passwordEncoder.encode(request.getNewPassword());

        user.setLoginPassword(hashNewPassword);
        user.setUpdatedBy(currentUser);
        user.setUpdatedAt(Instant.now());
        userRepository.save(user);

        CreateUpdateUserResponse responseData = new CreateUpdateUserResponse();
        responseData.setUserDTO(new UserDTO(user));

        return responseData;

    }
}
