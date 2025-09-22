package com.jeremiahsihombing.terraloom.terraloomcmsapi.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigInteger;
import java.time.Instant;

@Entity
@Setter
@Getter
@Table(name = "order_items")
@NoArgsConstructor
@AllArgsConstructor
public class OrderItem {

    @Id
    @Column(name = "order_item_reference")
    private String orderItemReference;

    @Column(name = "price_snapshot")
    private BigInteger priceSnapshot;

    @Column(name = "product_name_snapshot")
    private String productNameSnapshot;

    @Column(name = "product_image_url_snapshot")
    private String productImageUrlSnapshot;

    @Column(name = "product_image_url_secure_snapshot")
    private String productImageUrlSecureSnapshot;

    @Column(name = "quantity")
    private BigInteger quantity;

    @Column(name = "total")
    private BigInteger total;

    @Column(name = "updated_at")
    protected Instant updatedAt;

    @Column(name = "created_by", length = 100)
    protected String createdBy;

    @Column(name = "updated_by", length = 100)
    protected String updatedBy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_reference", referencedColumnName = "order_reference")
    private Order order;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", referencedColumnName = "id")
    private Product product;

}
