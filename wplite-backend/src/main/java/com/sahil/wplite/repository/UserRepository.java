package com.sahil.wplite.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sahil.wplite.entity.User;

public interface UserRepository
        extends JpaRepository<User, Long> {
    boolean existsByUsername(
            String username
    );
    boolean existsByEmail(
            String email
    );
    Optional<User> findByEmail(
            String email
    );
}