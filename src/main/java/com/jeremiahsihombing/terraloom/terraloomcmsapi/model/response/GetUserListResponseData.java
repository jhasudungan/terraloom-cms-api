package com.jeremiahsihombing.terraloom.terraloomcmsapi.model.response;

import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.dto.MetadataDTO;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.dto.UserDTO;
import lombok.Data;

import java.util.List;

@Data
public class GetUserListResponseData {
    private List<UserDTO> users;
    private MetadataDTO metadata;
}
