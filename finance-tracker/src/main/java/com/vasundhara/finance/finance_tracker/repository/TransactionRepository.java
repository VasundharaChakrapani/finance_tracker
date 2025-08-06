package com.vasundhara.finance.finance_tracker.repository;

import com.vasundhara.finance.finance_tracker.model.Category;
import com.vasundhara.finance.finance_tracker.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Integer> {

    List<Transaction> findByUserUsername(String username); // <- expects username

    @Query("SELECT SUM(t.amount) FROM Transaction t WHERE t.category = :category AND t.user.username = :username")
    Double getTotalAmountByCategory(@Param("category") Category category, @Param("username") String username);

    @Query("SELECT SUM(t.amount) FROM Transaction t WHERE t.type = :type AND t.user.username = :username")
    Double getTotalAmountByType(@Param("type") String type, @Param("username") String username);
}
