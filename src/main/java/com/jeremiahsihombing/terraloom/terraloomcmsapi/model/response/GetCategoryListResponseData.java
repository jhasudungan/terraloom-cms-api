package com.jeremiahsihombing.terraloom.terraloomcmsapi.model.response;

import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.dto.CategoryDTO;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.dto.MetadataDTO;
import lombok.*;

import java.util.List;

@Data
public class GetCategoryListResponseData {

    private List<CategoryDTO> categories;
    private MetadataDTO metadata;

}
