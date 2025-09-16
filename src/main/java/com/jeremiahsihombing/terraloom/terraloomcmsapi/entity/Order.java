package com.jeremiahsihombing.terraloom.terraloomcmsapi.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigInteger;
import java.time.Instant;
import java.util.List;

@Entity
@Setter
@Getter
@Table(name = "orders")
@NoArgsConstructor
@AllArgsConstructor
public class Order {

    @Id
    @Column(name = "order_reference")
    private String orderReference;

    @Column(name = "status")
    private String status;

    @Column(name = "delivery_address")
    private String deliveryAddress;

    @Column(name = "total")
    private BigInteger total;

    @Column(name = "order_date")
    protected Instant orderDate;

    @Column(name = "updated_at")
    protected Instant updatedAt;

    @Column(name = "created_by", length = 100)
    protected String createdBy;

    @Column(name = "updated_by", length = 100)
    protected String updatedBy;

    @Column(name = "deleted_at")
    protected Instant deletedAt;

    // Relationship - Account had many order
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "account_username", referencedColumnName = "username")
    private Account account;

    // Relationship - Order have many order_items
    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<OrderItem> orderItems;

    // One to One - Payment owns the relationship
    @OneToOne(mappedBy = "order", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Payment payment;

}
