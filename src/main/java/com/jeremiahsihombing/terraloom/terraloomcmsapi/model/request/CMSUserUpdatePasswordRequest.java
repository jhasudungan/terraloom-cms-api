package com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request;

import lombok.Data;

@Data
public class CMSUserUpdatePasswordRequest {
    private String oldPassword;
    private String newPassword;
}
