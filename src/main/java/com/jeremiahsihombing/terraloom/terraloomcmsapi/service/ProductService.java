package com.jeremiahsihombing.terraloom.terraloomcmsapi.service;

import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request.CreateUpdateProductRequest;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request.GetProductListRequest;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.response.*;

public interface ProductService {

    GetProductListResponseData getProductList(GetProductListRequest request);
    GetProductDetailResponseData getProductDetail(Long id);
    CreateUpdateProductResponseData createProduct(CreateUpdateProductRequest request);
    CreateUpdateProductResponseData updateProduct(CreateUpdateProductRequest request, Long id);
    void deleteProduct(Long id);


}
