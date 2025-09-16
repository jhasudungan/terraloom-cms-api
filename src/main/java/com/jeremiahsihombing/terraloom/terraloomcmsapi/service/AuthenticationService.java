package com.jeremiahsihombing.terraloom.terraloomcmsapi.service;

import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request.CMSUserLoginRequest;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.response.AuthenticationResponse;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.response.GetCurrentResponse;

public interface AuthenticationService {
    AuthenticationResponse loginCMSUser(CMSUserLoginRequest request);
    GetCurrentResponse getCurrent();
    String getLoggedInUsername();
    String getLoggedInRole();
}
