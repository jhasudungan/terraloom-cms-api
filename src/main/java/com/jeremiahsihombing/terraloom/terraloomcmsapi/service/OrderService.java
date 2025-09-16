package com.jeremiahsihombing.terraloom.terraloomcmsapi.service;

import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request.GetOrderListRequest;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request.UpdateOrderRequest;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.response.GetOrderDetailResponseData;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.response.GetOrderListResponseData;

public interface OrderService {

    GetOrderListResponseData getOrderList(GetOrderListRequest request);
    GetOrderDetailResponseData getOrderDetail(String orderReference);
    GetOrderDetailResponseData updateOrder(UpdateOrderRequest request, String orderReference);

}
