package com.jeremiahsihombing.terraloom.terraloomcmsapi.model.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.entity.Category;
import lombok.*;


@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(Include.NON_NULL)
@EqualsAndHashCode(callSuper = true)
public class CategoryDTO extends BaseDTO {

    private Long id;
    private String description;
    private String name;

    public CategoryDTO (Category category) {
        super(category.getIsActive(),
              category.getCreatedAt(),
              category.getUpdatedAt(),
              category.getCreatedBy(),
              category.getUpdatedBy());
        this.id = category.getId();
        this.name = category.getName();
        this.description = category.getDescription();
    }

}
