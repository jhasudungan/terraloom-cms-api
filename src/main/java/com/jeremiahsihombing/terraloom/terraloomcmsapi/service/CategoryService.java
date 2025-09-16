package com.jeremiahsihombing.terraloom.terraloomcmsapi.service;

import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request.CreateUpdateCategoryRequest;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request.GetCategoryListRequest;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.response.CreateUpdateCategoryResponseData;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.response.GetCategoryDetailResponseData;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.response.GetCategoryListResponseData;

public interface CategoryService {

    GetCategoryListResponseData getCategoryList(GetCategoryListRequest request);
    GetCategoryDetailResponseData getCategoryDetail(Long id);
    CreateUpdateCategoryResponseData createCategory(CreateUpdateCategoryRequest request);
    CreateUpdateCategoryResponseData updateCategory(CreateUpdateCategoryRequest request, Long id);
    void deleteCategory(Long id);

}
