package com.jeremiahsihombing.terraloom.terraloomcmsapi.controller.auth;

import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request.CMSUserLoginRequest;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.response.AuthenticationResponse;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request.GeneralResponse;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.response.GetCurrentResponse;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.service.AuthenticationService;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.util.ResponseUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthenticationService authenticationService;

    @Autowired
    private ResponseUtil responseUtil;

    @PostMapping("/login")
    public ResponseEntity<GeneralResponse<AuthenticationResponse>> loginUser(
            @RequestBody CMSUserLoginRequest request
    ) {

        AuthenticationResponse responseData = authenticationService
                .loginCMSUser(request);

        return responseUtil.sendSuccessResponse(responseData, 201);
    }

    @GetMapping("/me")
    @PreAuthorize("hasAnyRole('ADM','OPS')")
    public ResponseEntity<GeneralResponse<GetCurrentResponse>> getCurrentUser() {

        GetCurrentResponse responseData = authenticationService
                .getCurrent();

        return responseUtil.sendSuccessResponse(responseData, 200);
    }

}
