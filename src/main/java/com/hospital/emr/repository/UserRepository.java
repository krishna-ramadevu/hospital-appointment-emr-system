package com.hospital.emr.repository;

import com.hospital.emr.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * JPA Repository for User entity.
 * Provides CRUD operations and custom query for finding by email.
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Find a user by their email address (used for authentication)
    Optional<User> findByEmail(String email);

    // Check if an email is already registered
    boolean existsByEmail(String email);
}
