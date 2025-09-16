package com.jeremiahsihombing.terraloom.terraloomcmsapi.controller.v1;

import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request.GeneralResponse;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request.UpdateAccountRequest;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.response.GetAccountDetailResponseData;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.response.GetUserDetailResponseData;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.service.AccountService;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.util.ResponseUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/account")
public class AccountController {

    @Autowired
    private AccountService accountService;

    @Autowired
    private ResponseUtil responseUtil;

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADM','OPS')")
    public ResponseEntity<GeneralResponse<GetAccountDetailResponseData>> getAccountDetail(
            @PathVariable("id") String id
    ) {

        GetAccountDetailResponseData responseData = accountService
                .getAccountDetail(Long.valueOf(id));

        return responseUtil.sendSuccessResponse(responseData, 200);

    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADM','OPS')")
    public ResponseEntity<GeneralResponse<GetAccountDetailResponseData>> updateAccount(
            @PathVariable("id") String id,
            @RequestBody UpdateAccountRequest request
    ) {

        GetAccountDetailResponseData responseData = accountService
                .updateAccount(request, Long.valueOf(id));

        return responseUtil.sendSuccessResponse(responseData, 200);

    }

}
