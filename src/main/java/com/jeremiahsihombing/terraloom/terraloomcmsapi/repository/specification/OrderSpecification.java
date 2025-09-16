package com.jeremiahsihombing.terraloom.terraloomcmsapi.repository.specification;

import com.jeremiahsihombing.terraloom.terraloomcmsapi.entity.Order;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.entity.Product;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request.GetOrderListRequest;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class OrderSpecification {

    public Specification<Order> filter(GetOrderListRequest request) {
        return (root, query, cb) -> {

            List<Predicate> predicates = new ArrayList<>();

            // Filter by product ID
            if (request.getOrderReference() != null) {
                predicates.add(cb.equal(root.get("orderReference"), request.getOrderReference()));
            }

            if (query != null) {
                query.orderBy(cb.desc(root.get("orderDate")));
            }

            // Always exclude soft-deleted orders
            predicates.add(cb.isNull(root.get("deletedAt")));

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
