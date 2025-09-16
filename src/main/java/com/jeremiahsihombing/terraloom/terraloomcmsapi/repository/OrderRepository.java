package com.jeremiahsihombing.terraloom.terraloomcmsapi.repository;

import com.jeremiahsihombing.terraloom.terraloomcmsapi.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, String>, JpaSpecificationExecutor<Order> {

    // Unified query to get all order counts in one database call
    @Query("SELECT " +
            "COUNT(*) as total, " +
            "SUM(CASE WHEN o.status = 'PENDING' THEN 1 ELSE 0 END) as pending, " +
            "SUM(CASE WHEN o.status = 'FINISHED' THEN 1 ELSE 0 END) as finished, " +
            "SUM(CASE WHEN o.status = 'PAID' THEN 1 ELSE 0 END) as paid, " +
            "SUM(CASE WHEN o.status = 'CANCELLED' THEN 1 ELSE 0 END) as cancelled, " +
            "SUM(CASE WHEN o.status = 'FAILED' THEN 1 ELSE 0 END) as failed " +
            "FROM Order o")
    OrderCountProjection getOrderCounts();

    interface OrderCountProjection {
        Long getTotal();
        Long getPending();
        Long getFinished();
        Long getPaid();
        Long getCancelled();
        Long getFailed();
    }

    // CSV Report
    @Query(value = """
        SELECT 
            o.order_reference as orderReference,
            p.payment_reference as paymentReference,
            o.account_username as accountUsername,
            o.total as total,
            o.order_date as orderDate,
            o.status as orderStatus,
            p.status as paymentStatus,
            p.payment_date as paymentDate
        FROM orders o
        INNER JOIN payments p ON o.order_reference = p.order_reference
        WHERE o.order_date BETWEEN :startDate AND :endDate
        AND (:status IS NULL OR o.status = :status)
        """, nativeQuery = true)
    List<OrderPaymentReportProjection> getOrderReportForCSV(@Param("startDate") LocalDateTime startDate,
                                          @Param("endDate") LocalDateTime endDate,
                                          @Param("status") String status);

    interface OrderPaymentReportProjection {
        String getOrderReference();
        String getPaymentReference();
        String getAccountUsername();
        Long getTotal();
        LocalDateTime getOrderDate();
        String getOrderStatus();
        String getPaymentStatus();
        LocalDateTime getPaymentDate();
    }

}
