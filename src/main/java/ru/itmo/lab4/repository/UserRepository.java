package ru.itmo.lab4.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import ru.itmo.lab4.model.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}