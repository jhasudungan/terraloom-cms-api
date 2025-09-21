package com.jeremiahsihombing.terraloom.terraloomcmsapi.model.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.entity.Product;
import lombok.*;

import java.math.BigInteger;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(Include.NON_NULL)
@EqualsAndHashCode(callSuper = true)
public class ProductDTO extends BaseDTO {

    private Long id;
    private String name;
    private String description;
    private BigInteger stock;
    private BigInteger price;
    private String imageUrl;
    private String imageUrlSecure;
    private CategoryDTO category;

    public ProductDTO (Product product) {
        super(product.getIsActive(),
              product.getCreatedAt(),
              product.getUpdatedAt(),
              product.getCreatedBy(),
              product.getUpdatedBy());
        this.id = product.getId();
        this.name = product.getName();
        this.description = product.getDescription();
        this.stock = product.getStock();
        this.price = product.getPrice();
        this.imageUrl = product.getImageUrl();
        this.imageUrlSecure = product.getImageUrlSecure();

        CategoryDTO category = new CategoryDTO();
        category.setId(product.getCategory().getId());
        category.setName(product.getCategory().getName());

        this.category = category;
    }

}
