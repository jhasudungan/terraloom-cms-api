package com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request;

import lombok.*;


@Data
@EqualsAndHashCode(callSuper = true)
public class GetProductListRequest extends BaseRequest {

    private String name;
    private String categoryName;
    private Long categoryId;

}
