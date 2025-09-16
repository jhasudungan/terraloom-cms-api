package com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request;

import lombok.*;

@Data
public class GeneralResponse<T> {

    private String responseCode;
    private String responseMessage;
    private T data;

}
