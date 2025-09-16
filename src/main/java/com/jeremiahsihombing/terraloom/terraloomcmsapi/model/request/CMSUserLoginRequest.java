package com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request;

import lombok.*;

@Data
public class CMSUserLoginRequest {
    private String username;
    private String password;
}
