package com.jeremiahsihombing.terraloom.terraloomcmsapi.model.response;

import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.dto.OrderPaymentAndItemsDTO;
import lombok.*;

@Data
public class GetOrderDetailResponseData {

    private OrderPaymentAndItemsDTO order;
}
