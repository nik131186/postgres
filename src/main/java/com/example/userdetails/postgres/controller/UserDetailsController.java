package com.example.userdetails.postgres.controller;

import com.example.userdetails.postgres.doa.UserDetails;
import com.example.userdetails.postgres.health.CustomHealthIndicator;
import com.example.userdetails.postgres.service.ISBNService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.userdetails.postgres.service.UserDetailsService;
import org.springframework.web.servlet.mvc.condition.ProducesRequestCondition;

import java.util.List;

@RestController
@RequestMapping("/user/v1")
public class UserDetailsController {

    @Autowired
    private UserDetailsService userDetaisService;

    @Autowired
    private ISBNService isbnService;

    @CrossOrigin(origins = "http://localhost:3000")
    @GetMapping(value = "/getAllEmployees", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<UserDetails>> getAllEmployees(){
        return ResponseEntity.ok().body(userDetaisService.getAllUserDetails());
    }

    @GetMapping(value = "/publicIsbn", produces = MediaType.APPLICATION_XML_VALUE)
    @ResponseBody
    public ResponseEntity<?> getListofISBN() {
        return ResponseEntity.ok().body(isbnService.getISBNDetails());
    }

    @GetMapping(value = "/health", produces = MediaType.APPLICATION_XML_VALUE)
    @ResponseBody
    public ResponseEntity<?> healthStatus() {
       // return ResponseEntity.ok().body(healthIndicator.health());
        return ResponseEntity.ok().body("Application is running fine");
    }




}
