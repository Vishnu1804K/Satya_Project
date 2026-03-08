package com.twitter.user.repository;

import com.twitter.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

    Optional<User> findByUsername(String username);

    Page<User> findByFirstNameContainingIgnoreCaseOrUsernameContainingIgnoreCase(String firstName, String username, Pageable pageable);
}
