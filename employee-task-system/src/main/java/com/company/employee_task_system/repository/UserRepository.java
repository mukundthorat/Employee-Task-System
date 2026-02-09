package com.company.employee_task_system.repository;

import com.company.employee_task_system.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {
    //its an optional user can or cannot exists
    Optional<User> findByEmail(String email);
}
