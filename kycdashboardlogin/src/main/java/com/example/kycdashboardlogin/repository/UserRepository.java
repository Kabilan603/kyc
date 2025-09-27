package com.example.kycdashboardlogin.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.kycdashboardlogin.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByLoginKey(String loginKey);
}
