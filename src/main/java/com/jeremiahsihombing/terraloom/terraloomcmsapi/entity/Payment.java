package com.jeremiahsihombing.terraloom.terraloomcmsapi.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.sql.results.graph.Fetch;

import java.math.BigInteger;
import java.time.Instant;

@Entity
@Setter
@Getter
@Table(name = "payments")
@NoArgsConstructor
@AllArgsConstructor
public class Payment {

    @Id
    @Column(name = "payment_reference")
    private String paymentReference;

    @Column(name = "total")
    private BigInteger total;

    @Column(name = "status")
    private String status;

    @Column(name = "payment_date")
    private Instant paymentDate;

    @Column(name = "card_holder_name")
    private String cardHolderName;

    @Column(name = "card_number")
    private String cardNumber;

    @Column(name = "updated_at")
    protected Instant updatedAt;

    @Column(name = "created_by", length = 100)
    protected String createdBy;

    @Column(name = "updated_by", length = 100)
    protected String updatedBy;

    @Column(name = "deleted_at")
    protected Instant deletedAt;

    // Relationship: Order have one Payment
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_reference", referencedColumnName = "order_reference")
    private Order order;

}
