package org.substring.auth.backend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.substring.auth.backend.entities.User;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
    boolean existsByEmail(String email);


    Optional<User> findByEmail(String email);
}
