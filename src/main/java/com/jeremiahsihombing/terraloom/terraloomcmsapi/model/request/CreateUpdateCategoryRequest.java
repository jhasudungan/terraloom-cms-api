package com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request;

import lombok.*;

@Data
public class CreateUpdateCategoryRequest {

    private String name;
    private String description;
    private Boolean isActive;

}
