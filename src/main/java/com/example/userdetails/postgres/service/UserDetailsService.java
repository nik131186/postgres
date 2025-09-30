package com.example.userdetails.postgres.service;

import com.example.userdetails.postgres.doa.UserDetails;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.userdetails.postgres.repository.EmployeeRepo;

import java.util.List;

@Service
@Slf4j
public class UserDetailsService {

    @Autowired
    private EmployeeRepo employeeRepo;

    public UserDetailsService(EmployeeRepo employeeRepo) {
        this.employeeRepo = employeeRepo;
    }

    public List<UserDetails> getAllUserDetails () {
        return employeeRepo.findAll();

    }
}

