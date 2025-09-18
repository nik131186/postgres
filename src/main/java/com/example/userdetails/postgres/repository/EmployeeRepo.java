package com.example.userdetails.postgres.repository;

import com.example.userdetails.postgres.doa.UserDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepo extends JpaRepository<UserDetails, Integer> {
    }

