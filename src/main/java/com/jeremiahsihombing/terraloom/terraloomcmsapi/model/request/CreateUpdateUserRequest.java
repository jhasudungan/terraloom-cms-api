package com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request;

import lombok.Data;

@Data
public class CreateUpdateUserRequest {
    private String username;
    private String email;
    private String password;
    private String displayName;
    private Boolean isActive;
}
