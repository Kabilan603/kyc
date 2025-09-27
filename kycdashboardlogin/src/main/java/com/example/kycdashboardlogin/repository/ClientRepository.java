package com.example.kycdashboardlogin.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.kycdashboardlogin.entity.Client; 

import java.util.List;

@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {
    @Query("SELECT c FROM Client c WHERE " +
           "c.recordNumber LIKE %:search% OR " +
           "c.fullName LIKE %:search% OR " +
           "c.accountType LIKE %:search% OR " +
           "c.address LIKE %:search% OR " +
           "c.mobile LIKE %:search% OR " +
           "c.email LIKE %:search%")
    List<Client> searchClients(@Param("search") String search);
}