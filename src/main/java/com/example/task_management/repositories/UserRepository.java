package com.example.task_management.repositories;

import com.example.task_management.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findUserByEmail(String email);
    boolean existsByEmail(String email);

    //@Query(value = "SELECT u FROM User u")
    @Query(value = "SELECT * FROM users", nativeQuery = true)
    List<User> getUsers();

}
