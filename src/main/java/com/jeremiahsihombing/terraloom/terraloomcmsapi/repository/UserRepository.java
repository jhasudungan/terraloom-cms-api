package com.jeremiahsihombing.terraloom.terraloomcmsapi.repository;

import com.jeremiahsihombing.terraloom.terraloomcmsapi.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> , JpaSpecificationExecutor<User> {
    Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email);

    @Query("SELECT " +
            "COUNT(*) as total " +
            "FROM User a")
    UserRepository.UserCountProjection getUserCounts();

    interface UserCountProjection {
        Long getTotal();
    }

}
