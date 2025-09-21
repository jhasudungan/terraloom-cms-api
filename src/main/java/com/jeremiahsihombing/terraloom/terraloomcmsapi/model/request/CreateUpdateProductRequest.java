package com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request;

import lombok.*;

import java.math.BigInteger;

@Data
public class CreateUpdateProductRequest {

    private String name;
    private String description;
    private Long categoryId;
    private BigInteger stock;
    private BigInteger price;
    private String imageUrl;
    private String imageUrlSecure;
    private Boolean isActive;

}
