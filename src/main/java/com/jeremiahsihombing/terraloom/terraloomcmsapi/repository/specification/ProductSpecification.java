package com.jeremiahsihombing.terraloom.terraloomcmsapi.repository.specification;

import com.jeremiahsihombing.terraloom.terraloomcmsapi.entity.Product;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request.GetProductListRequest;
import io.micrometer.common.util.StringUtils;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class ProductSpecification {

    public Specification<Product> filter(GetProductListRequest request) {
        return (root, query, cb) -> {

            List<Predicate> predicates = new ArrayList<>();

            // Filter by product name
            if (StringUtils.isNotBlank(request.getName())) {
                predicates.add(cb.like(
                        cb.lower(root.get("name")),
                        "%" + request.getName().toLowerCase() + "%"
                ));
            }

            // Filter by category ID
            if (request.getCategoryId() != null) {
                predicates.add(cb.equal(root.get("category").get("id"), request.getCategoryId()));
            }

            // Filter by categoryName
            if (StringUtils.isNotBlank(request.getCategoryName())) {
                predicates.add(cb.like(
                        cb.lower(root.get("category").get("name")),
                        "%" + request.getCategoryName().toLowerCase() + "%"
                ));
            }

            // Filter by product ID
            if (request.getId() != null) {
                predicates.add(cb.equal(root.get("id"), request.getId()));
            }

            // Filter by active status
            if (request.getIsActive() != null) {
                predicates.add(cb.equal(root.get("isActive"), request.getIsActive()));
            }

            // Always exclude soft-deleted products
            predicates.add(cb.isNull(root.get("deletedAt")));

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
