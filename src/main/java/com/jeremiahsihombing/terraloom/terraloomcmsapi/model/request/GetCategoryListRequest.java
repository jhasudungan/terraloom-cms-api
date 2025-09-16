package com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request;

import lombok.*;

@Data
@EqualsAndHashCode(callSuper = true)
public class GetCategoryListRequest extends BaseRequest {

    private String name;

}
