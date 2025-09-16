package com.jeremiahsihombing.terraloom.terraloomcmsapi.service;


import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request.GetAccountListRequest;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request.UpdateAccountRequest;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.response.GetAccountDetailResponseData;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.response.GetAccountListResponseData;

public interface AccountService {

    GetAccountListResponseData getAccountList(GetAccountListRequest request);
    GetAccountDetailResponseData getAccountDetail(Long id);
    GetAccountDetailResponseData updateAccount(UpdateAccountRequest request, Long id);
}
