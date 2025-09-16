package com.jeremiahsihombing.terraloom.terraloomcmsapi.repository;

import com.jeremiahsihombing.terraloom.terraloomcmsapi.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderItemRepository extends JpaRepository<OrderItem, String> {
}
