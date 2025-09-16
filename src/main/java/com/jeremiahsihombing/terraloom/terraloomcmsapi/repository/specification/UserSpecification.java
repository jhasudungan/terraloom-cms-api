package com.jeremiahsihombing.terraloom.terraloomcmsapi.repository.specification;

import com.jeremiahsihombing.terraloom.terraloomcmsapi.entity.User;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request.GetUserListRequest;
import io.micrometer.common.util.StringUtils;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class UserSpecification {

    public Specification<User> filter(GetUserListRequest request) {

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

            // Filter by username
            if (StringUtils.isNotBlank(request.getUsername())) {
                predicates.add(cb.like(
                        cb.lower(root.get("username")),
                        "%" + request.getUsername().toLowerCase() + "%"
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
