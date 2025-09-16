package com.jeremiahsihombing.terraloom.terraloomcmsapi.controller.v1;

import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request.CreateUpdateCategoryRequest;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.response.CreateUpdateCategoryResponseData;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request.GeneralResponse;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.response.GetCategoryDetailResponseData;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.service.CategoryService;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.util.ResponseUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/category")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private ResponseUtil responseUtil;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADM','OPS')")
    public ResponseEntity<GeneralResponse<CreateUpdateCategoryResponseData>> createCategory(
            @RequestBody CreateUpdateCategoryRequest request
            ) {

        CreateUpdateCategoryResponseData responseData = categoryService
                .createCategory(request);

        return responseUtil.sendSuccessResponse(responseData, 201);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADM','OPS')")
    public ResponseEntity<GeneralResponse<GetCategoryDetailResponseData>> getCategoryDetail(
            @PathVariable("id") String id
    ) {

        GetCategoryDetailResponseData responseData = categoryService
                .getCategoryDetail(Long.valueOf(id));

        return responseUtil.sendSuccessResponse(responseData, 200);

    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADM','OPS')")
    public ResponseEntity<GeneralResponse<CreateUpdateCategoryResponseData>> updateCategory(
            @PathVariable("id") String id,
            @RequestBody CreateUpdateCategoryRequest request
    ) {

        CreateUpdateCategoryResponseData responseData = categoryService
                .updateCategory(
                        request,
                        Long.valueOf(id)
                );

        return responseUtil.sendSuccessResponse(responseData, 202);

    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADM','OPS')")
    public ResponseEntity<GeneralResponse<Object>> deleteCategory(
            @PathVariable("id") String id
    ) {

          categoryService
                .deleteCategory(
                        Long.valueOf(id)
                );

        return responseUtil.sendSuccessResponse(null, 202);

    }
}
