package com.jeremiahsihombing.terraloom.terraloomcmsapi.repository;

import com.jeremiahsihombing.terraloom.terraloomcmsapi.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long>, JpaSpecificationExecutor<Product> {

}
