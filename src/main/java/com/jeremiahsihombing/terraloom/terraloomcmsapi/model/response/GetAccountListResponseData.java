package com.jeremiahsihombing.terraloom.terraloomcmsapi.model.response;

import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.dto.AccountDTO;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.dto.MetadataDTO;
import lombok.*;

import java.util.List;

@Data
public class GetAccountListResponseData {

    private List<AccountDTO> accounts;
    private MetadataDTO metadata;

}
