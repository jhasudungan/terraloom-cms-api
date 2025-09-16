package com.jeremiahsihombing.terraloom.terraloomcmsapi.controller.v1;

import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request.CreateUpdateProductRequest;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request.GeneralResponse;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.response.*;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.service.ProductService;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.util.ResponseUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/product")
public class ProductController {

    @Autowired
    private ProductService productService;

    @Autowired
    private ResponseUtil responseUtil;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADM','USER')")
    public ResponseEntity<GeneralResponse<CreateUpdateProductResponseData>> createProduct(
            @RequestBody CreateUpdateProductRequest request
    ) {

        CreateUpdateProductResponseData responseData = productService
                .createProduct(request);

        return responseUtil.sendSuccessResponse(responseData, 201);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADM','USER')")
    public ResponseEntity<GeneralResponse<GetProductDetailResponseData>> getProductDetail(
            @PathVariable("id") String id
    ) {

        GetProductDetailResponseData responseData = productService
                .getProductDetail(Long.valueOf(id));

        return responseUtil.sendSuccessResponse(responseData, 200);

    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADM','USER')")
    public ResponseEntity<GeneralResponse<CreateUpdateProductResponseData>> updateProduct(
            @PathVariable("id") String id,
            @RequestBody CreateUpdateProductRequest request
    ) {

        CreateUpdateProductResponseData responseData = productService
                .updateProduct(
                        request,
                        Long.valueOf(id)
                );

        return responseUtil.sendSuccessResponse(responseData, 202);

    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADM','USER')")
    public ResponseEntity<GeneralResponse<Object>> deleteProduct(
            @PathVariable("id") String id
    ) {

        productService
                .deleteProduct(
                        Long.valueOf(id)
                );

        return responseUtil.sendSuccessResponse(null, 202);

    }

}
