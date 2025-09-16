package com.jeremiahsihombing.terraloom.terraloomcmsapi.controller.v1;

import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request.GeneralResponse;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request.UpdateOrderRequest;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.response.GetOrderDetailResponseData;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.service.OrderService;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.util.ResponseUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @Autowired
    private ResponseUtil responseUtil;

    @GetMapping("/{orderReference}")
    @PreAuthorize("hasAnyRole('ADM','USER')")
    public ResponseEntity<GeneralResponse<GetOrderDetailResponseData>> getOrderDetail(
            @PathVariable("orderReference") String orderReference
    ) {

        GetOrderDetailResponseData responseData = orderService
                .getOrderDetail(orderReference);

        return responseUtil.sendSuccessResponse(responseData, 200);

    }

    @PutMapping("/{orderReference}")
    @PreAuthorize("hasAnyRole('ADM','USER')")
    public ResponseEntity<GeneralResponse<GetOrderDetailResponseData>> updateOrder(
            @PathVariable("orderReference") String orderReference,
            @RequestBody UpdateOrderRequest request
            ) {

        GetOrderDetailResponseData responseData = orderService
                .updateOrder(request, orderReference);

        return responseUtil.sendSuccessResponse(responseData, 200);

    }
}
