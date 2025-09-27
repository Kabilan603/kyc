package com.example.kycdashboardlogin.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String loginKey;

    public User() {}
    public User(String loginKey) { this.loginKey = loginKey; }

    public Long getId() { return id; }
    public String getLoginKey() { return loginKey; }
    public void setLoginKey(String loginKey) { this.loginKey = loginKey; }
}
