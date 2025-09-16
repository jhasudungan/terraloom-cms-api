package com.jeremiahsihombing.terraloom.terraloomcmsapi.service;

import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request.GetUserListRequest;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request.UpdatePasswordRequest;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request.CreateUpdateUserRequest;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.response.CreateUpdateUserResponse;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.response.GetUserDetailResponseData;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.response.GetUserListResponseData;

public interface UserService {
    CreateUpdateUserResponse createUser(CreateUpdateUserRequest request);
    GetUserListResponseData getUserList(GetUserListRequest request);
    GetUserDetailResponseData getUserDetail(Long id);
    CreateUpdateUserResponse updateUser(CreateUpdateUserRequest request, Long id);
    CreateUpdateUserResponse updatePassword(UpdatePasswordRequest request);
}
