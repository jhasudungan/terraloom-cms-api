package com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request;

import lombok.Data;

@Data
public class GetOrderListRequest {

    private Boolean isPaginate;
    private Integer page;
    private Integer perPage;
    private String orderReference;

}
