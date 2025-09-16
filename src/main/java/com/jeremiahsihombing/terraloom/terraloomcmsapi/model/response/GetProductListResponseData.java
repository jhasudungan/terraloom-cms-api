package com.jeremiahsihombing.terraloom.terraloomcmsapi.model.response;

import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.dto.MetadataDTO;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.dto.ProductDTO;
import lombok.*;

import java.util.List;

@Data
public class GetProductListResponseData {

    private List<ProductDTO> products;
    private MetadataDTO metadata;

}
