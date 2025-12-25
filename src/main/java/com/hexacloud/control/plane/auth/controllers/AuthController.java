package com.hexacloud.control.plane.auth.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hexacloud.control.plane.auth.DTOs.DTOLogin;
import com.hexacloud.control.plane.auth.service.AuthService;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {
    private final AuthService service;
    
    AuthController(AuthService service) {
        this.service = service;
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody DTOLogin login) {
        return ResponseEntity.ok(service.login(login));
    }

    @PostMapping("/refresh")
    public String refresh(@RequestBody String entity) {

        return entity;
    }


    @PostMapping("/logout")
    public String logout(@RequestBody String entity) {

        return entity;
    }

    @GetMapping("/me")
    public String getUser(@RequestParam String param) {
        return new String();
    }
    
}
