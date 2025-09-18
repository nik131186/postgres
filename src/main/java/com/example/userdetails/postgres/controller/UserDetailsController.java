package com.example.userdetails.postgres.controller;

import com.example.userdetails.postgres.doa.UserDetails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.userdetails.postgres.service.UserDetailsService;

import java.util.List;

@RestController
@RequestMapping("/user/v1")
public class UserDetailsController {

    @Autowired
    private UserDetailsService userDetaisService;

    @CrossOrigin(origins = "http://localhost:3000")
    @GetMapping(value = "/getAllEmployees", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<UserDetails>> getAllEmployees(){
        return ResponseEntity.ok().body(userDetaisService.getAllUserDetails());
    }

}
