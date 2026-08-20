package com.diuhealthcarecure.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.diuhealthcarecure.backend.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
    long countByRole(String role);
}
