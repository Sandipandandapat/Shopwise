package com.shopwise.auth_service.repository;

import com.shopwise.auth_service.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuthRepository extends JpaRepository<User,Long> {
    User findByEmail(String email);
}
