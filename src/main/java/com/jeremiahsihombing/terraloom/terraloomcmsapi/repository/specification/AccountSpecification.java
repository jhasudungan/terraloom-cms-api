package com.jeremiahsihombing.terraloom.terraloomcmsapi.repository.specification;

import com.jeremiahsihombing.terraloom.terraloomcmsapi.entity.Account;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request.GetAccountListRequest;
import io.micrometer.common.util.StringUtils;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class AccountSpecification {

    public Specification<Account> filter(GetAccountListRequest request) {
        return (root, query, cb) -> {

            List<Predicate> predicates = new ArrayList<>();

            // Filter by display name
            if (StringUtils.isNotBlank(request.getDisplayName())) {
                predicates.add(cb.like(
                        cb.lower(root.get("displayName")),
                        "%" + request.getDisplayName().toLowerCase() + "%"
                ));
            }

            // Filter by email
            if (StringUtils.isNotBlank(request.getEmail())) {
                predicates.add(cb.like(
                        cb.lower(root.get("email")),
                        "%" + request.getEmail()+ "%"
                ));
            }

            // filter by username
            if (request.getUsername() != null) {
                predicates.add(cb.equal(root.get("username"), request.getUsername()));
            }

            // Filter by active status
            if (request.getIsActive() != null) {
                predicates.add(cb.equal(root.get("isActive"), request.getIsActive()));
            }

            // Always exclude soft-deleted orders
            predicates.add(cb.isNull(root.get("deletedAt")));

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
