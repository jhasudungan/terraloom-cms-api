package com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BaseRequest {

    private Boolean isPaginate;
    private Integer page;
    private Integer perPage;
    private Long id;
    private Boolean isActive;

}
