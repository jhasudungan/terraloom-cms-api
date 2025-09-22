package com.jeremiahsihombing.terraloom.terraloomcmsapi.model.dto;

import com.jeremiahsihombing.terraloom.terraloomcmsapi.entity.OrderItem;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigInteger;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderItemDTO {

    private String orderItemReference;
    private BigInteger quantity;
    private BigInteger priceSnapshot;
    private BigInteger total;
    private ProductDTO product;

    public OrderItemDTO(OrderItem orderItem) {

        this.setOrderItemReference(orderItem.getOrderItemReference());
        this.setQuantity(orderItem.getQuantity());
        this.setPriceSnapshot(orderItem.getPriceSnapshot());
        this.setTotal(orderItem.getTotal());

        ProductDTO productDTO = new ProductDTO();
        productDTO.setId(orderItem.getProduct().getId());
        productDTO.setName(orderItem.getProductNameSnapshot());
        productDTO.setImageUrl(orderItem.getProductImageUrlSnapshot());
        productDTO.setImageUrlSecure(orderItem.getProductImageUrlSecureSnapshot());

        this.setProduct(productDTO);

    }
}
