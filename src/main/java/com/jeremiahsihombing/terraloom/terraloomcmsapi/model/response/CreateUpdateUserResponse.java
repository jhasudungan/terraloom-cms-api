package com.jeremiahsihombing.terraloom.terraloomcmsapi.model.response;

import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.dto.UserDTO;
import lombok.Data;

@Data
public class CreateUpdateUserResponse {
    private UserDTO userDTO;
}
