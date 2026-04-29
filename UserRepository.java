package com.anantixia.ixia.jwt.repo;

import com.anantixia.ixia.jwt.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // JPA derives SQL: SELECT * FROM users WHERE email = ?
    Optional<User> findByEmail(String email);

    // Check if email already taken during registration
    Boolean existsByEmail(String email);
}