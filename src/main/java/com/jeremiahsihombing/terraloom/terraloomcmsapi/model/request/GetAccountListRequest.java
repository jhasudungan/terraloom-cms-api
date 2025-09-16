package com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class GetAccountListRequest extends BaseRequest {

    private String username;
    private String email;
    private String displayName;

}
