package com.jeremiahsihombing.terraloom.terraloomcmsapi.controller.v1;

import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request.*;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.response.*;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.service.*;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.util.ResponseUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1")
public class ListController {

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private ProductService productService;

    @Autowired
    private UserService userService;

    @Autowired
    private OrderService orderService;

    @Autowired
    private AccountService accountService;

    @Autowired
    private ResponseUtil responseUtil;

    @GetMapping("categories")
    @PreAuthorize("hasAnyRole('ADM','OPS')")
    public ResponseEntity<GeneralResponse<GetCategoryListResponseData>> getCategoryList(
            @RequestParam("isPaginate") String isPaginate,
            @RequestParam("perPage") String perPage,
            @RequestParam("page") String page,
            @RequestParam("id") String id,
            @RequestParam("name") String name,
            @RequestParam("isActive") String isActive
    ) {

        GetCategoryListRequest request = new GetCategoryListRequest();
        request.setIsPaginate(Boolean.valueOf(isPaginate));

        if (StringUtils.isNotBlank(page)) {
            request.setPage(Integer.valueOf(page));
        } else {
            request.setPage(0);
        }

        if (StringUtils.isNotBlank(perPage)) {
            request.setPerPage(Integer.valueOf(perPage));
        } else {
            request.setPerPage(0);
        }

        if (StringUtils.isNotBlank(id)) {
            request.setId(Long.valueOf(id));
        }

        if (StringUtils.isNotBlank(name)) {
            request.setName(name);
        }

        if (StringUtils.isNotBlank(isActive)) {
            request.setIsActive(Boolean.valueOf(isActive));
        }

        GetCategoryListResponseData responseData = categoryService
                .getCategoryList(request);

        return responseUtil.sendSuccessResponse(responseData, 200);

    }


    @GetMapping("products")
    @PreAuthorize("hasAnyRole('ADM','OPS')")
    public ResponseEntity<GeneralResponse<GetProductListResponseData>> getProductList(
            @RequestParam("isPaginate") String isPaginate,
            @RequestParam("perPage") String perPage,
            @RequestParam("page") String page,
            @RequestParam("id") String id,
            @RequestParam("name") String name,
            @RequestParam("categoryName") String categoryName,
            @RequestParam("categoryId") String categoryId,
            @RequestParam("isActive") String isActive
    ) {

        GetProductListRequest request = new GetProductListRequest();
        request.setIsPaginate(Boolean.valueOf(isPaginate));

        if (StringUtils.isNotBlank(page)) {
            request.setPage(Integer.valueOf(page));
        } else {
            request.setPage(0);
        }

        if (StringUtils.isNotBlank(perPage)) {
            request.setPerPage(Integer.valueOf(perPage));
        } else {
            request.setPerPage(0);
        }

        if (StringUtils.isNotBlank(id)) {
            request.setId(Long.valueOf(id));
        }

        if (StringUtils.isNotBlank(name)) {
            request.setName(name);
        }

        if (StringUtils.isNotBlank(categoryId)) {
            request.setCategoryId(Long.valueOf(categoryId));
        }

        if (StringUtils.isNotBlank(categoryName)) {
            request.setCategoryName(categoryName);
        }

        if (StringUtils.isNotBlank(isActive)) {
            request.setIsActive(Boolean.valueOf(isActive));
        }

        GetProductListResponseData responseData = productService
                .getProductList(request);

        return responseUtil.sendSuccessResponse(responseData, 200);

    }


    @GetMapping("users")
    @PreAuthorize("hasAnyRole('ADM','OPS')")
    public ResponseEntity<GeneralResponse<GetUserListResponseData>> getUserList(
            @RequestParam("isPaginate") String isPaginate,
            @RequestParam("perPage") String perPage,
            @RequestParam("page") String page,
            @RequestParam("id") String id,
            @RequestParam("displayName") String displayName,
            @RequestParam("username") String username,
            @RequestParam("email") String email,
            @RequestParam("isActive") String isActive
    ) {

        GetUserListRequest request = new GetUserListRequest();
        request.setIsPaginate(Boolean.valueOf(isPaginate));

        if (StringUtils.isNotBlank(page)) {
            request.setPage(Integer.valueOf(page));
        } else {
            request.setPage(0);
        }

        if (StringUtils.isNotBlank(perPage)) {
            request.setPerPage(Integer.valueOf(perPage));
        } else {
            request.setPerPage(0);
        }

        if (StringUtils.isNotBlank(id)) {
            request.setId(Long.valueOf(id));
        }

        if (StringUtils.isNotBlank(displayName)) {
            request.setDisplayName(displayName);
        }

        if (StringUtils.isNotBlank(username)) {
            request.setUsername(username);
        }

        if (StringUtils.isNotBlank(email)) {
            request.setEmail(email);
        }

        if (StringUtils.isNotBlank(isActive)) {
            request.setIsActive(Boolean.valueOf(isActive));
        }

        GetUserListResponseData responseData = userService
                                                .getUserList(request);

        return responseUtil.sendSuccessResponse(responseData, 200);

    }

    @GetMapping("orders")
    @PreAuthorize("hasAnyRole('ADM','OPS')")
    public ResponseEntity<GeneralResponse<GetOrderListResponseData>> getOrderList(
            @RequestParam("isPaginate") String isPaginate,
            @RequestParam("perPage") String perPage,
            @RequestParam("page") String page,
            @RequestParam("orderReference") String orderReference
    ) {

        GetOrderListRequest request = new GetOrderListRequest();
        request.setIsPaginate(Boolean.valueOf(isPaginate));

        if (StringUtils.isNotBlank(page)) {
            request.setPage(Integer.valueOf(page));
        } else {
            request.setPage(0);
        }

        if (StringUtils.isNotBlank(perPage)) {
            request.setPerPage(Integer.valueOf(perPage));
        } else {
            request.setPerPage(0);
        }

        if (StringUtils.isNotBlank(orderReference)) {
            request.setOrderReference(orderReference);
        }

        GetOrderListResponseData responseData = orderService
                .getOrderList(request);

        return responseUtil.sendSuccessResponse(responseData, 200);

    }

    @GetMapping("accounts")
    @PreAuthorize("hasAnyRole('ADM','OPS')")
    public ResponseEntity<GeneralResponse<GetAccountListResponseData>> getAccountList(
            @RequestParam("isPaginate") String isPaginate,
            @RequestParam("perPage") String perPage,
            @RequestParam("page") String page,
            @RequestParam("username") String username,
            @RequestParam("displayName") String displayName,
            @RequestParam("email") String email,
            @RequestParam("isActive") String isActive
    ) {

        GetAccountListRequest request = new GetAccountListRequest();
        request.setIsPaginate(Boolean.valueOf(isPaginate));

        if (StringUtils.isNotBlank(page)) {
            request.setPage(Integer.valueOf(page));
        } else {
            request.setPage(0);
        }

        if (StringUtils.isNotBlank(perPage)) {
            request.setPerPage(Integer.valueOf(perPage));
        } else {
            request.setPerPage(0);
        }

        if (StringUtils.isNotBlank(username)) {
            request.setUsername(username);
        }

        if (StringUtils.isNotBlank(displayName)) {
            request.setDisplayName(displayName);
        }

        if (StringUtils.isNotBlank(email)) {
            request.setEmail(email);
        }

        if (StringUtils.isNotBlank(isActive)) {
            request.setIsActive(Boolean.valueOf(isActive));
        }

        GetAccountListResponseData responseData = accountService
                .getAccountList(request);

        return responseUtil.sendSuccessResponse(responseData, 200);

    }


}
