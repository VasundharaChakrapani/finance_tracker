package com.vasundhara.finance.finance_tracker.repository;

import com.vasundhara.finance.finance_tracker.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}
