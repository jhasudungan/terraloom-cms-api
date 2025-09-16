package com.jeremiahsihombing.terraloom.terraloomcmsapi.controller.v1;

import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request.CreateUpdateUserRequest;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request.GeneralResponse;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request.UpdatePasswordRequest;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.response.*;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.service.UserService;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.util.ResponseUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/user")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private ResponseUtil responseUtil;

    @PostMapping
    @PreAuthorize("hasRole('ADM')")
    public ResponseEntity<GeneralResponse<CreateUpdateUserResponse>> createUser(
            @RequestBody CreateUpdateUserRequest request
    ) {

        CreateUpdateUserResponse responseData = userService
                .createUser(request);

        return responseUtil
                .sendSuccessResponse(responseData, 201);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADM','OPS')")
    public ResponseEntity<GeneralResponse<GetUserDetailResponseData>> getUserDetail(
            @PathVariable("id") String id
    ) {

        GetUserDetailResponseData responseData = userService
                .getUserDetail(Long.valueOf(id));

        return responseUtil.sendSuccessResponse(responseData, 200);

    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADM','OPS')")
    public ResponseEntity<GeneralResponse<CreateUpdateUserResponse>> updateUser(
            @PathVariable("id") String id,
            @RequestBody CreateUpdateUserRequest request
    ) {

        CreateUpdateUserResponse responseData = userService
                .updateUser(
                        request,
                        Long.valueOf(id)
                );

        return responseUtil.sendSuccessResponse(responseData, 202);

    }

    @PutMapping("/update-password")
    @PreAuthorize("hasAnyRole('ADM','OPS')")
    public ResponseEntity<GeneralResponse<CreateUpdateUserResponse>> updatePassword(
            @RequestBody UpdatePasswordRequest request
    ) {

        CreateUpdateUserResponse responseData = userService.updatePassword(request);
        return responseUtil.sendSuccessResponse(responseData, 202);

    }

}
