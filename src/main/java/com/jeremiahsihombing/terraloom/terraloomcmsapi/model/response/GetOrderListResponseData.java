package com.jeremiahsihombing.terraloom.terraloomcmsapi.model.response;

import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.dto.MetadataDTO;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.dto.OrderAndPaymentDTO;
import lombok.*;

import java.util.List;

@Data
public class GetOrderListResponseData {
    List<OrderAndPaymentDTO> orders;
    MetadataDTO metadata;
}
