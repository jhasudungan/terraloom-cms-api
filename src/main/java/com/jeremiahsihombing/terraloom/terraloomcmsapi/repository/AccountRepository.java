package com.jeremiahsihombing.terraloom.terraloomcmsapi.repository;


import com.jeremiahsihombing.terraloom.terraloomcmsapi.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long>, JpaSpecificationExecutor<Account> {

    @Query("SELECT " +
            "COUNT(*) as total, " +
            "SUM(CASE WHEN a.isActive = true THEN 1 ELSE 0 END) as active, " +
            "SUM(CASE WHEN a.isActive = false THEN 1 ELSE 0 END) as inactive " +
            "FROM Account a")
    AccountRepository.AccountCountProjection getAccountCounts();

    interface AccountCountProjection {
        Long getTotal();
        Long getActive();
        Long getInactive();
    }

}
