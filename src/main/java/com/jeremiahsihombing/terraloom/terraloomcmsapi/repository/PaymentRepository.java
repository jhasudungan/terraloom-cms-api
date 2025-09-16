package com.jeremiahsihombing.terraloom.terraloomcmsapi.repository;

import com.jeremiahsihombing.terraloom.terraloomcmsapi.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, String> {
}
