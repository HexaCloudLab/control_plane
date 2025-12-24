package com.hexacloud.control.plane.auth.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hexacloud.control.plane.auth.DTOs.DTOLogin;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {
    
    @PostMapping("/login")
    public String login(@RequestBody DTOLogin login) {
        
        return "";
    }

    @PostMapping("/refresh")
    public String refresh(@RequestBody String entity) {
        //TODO: process POST request
        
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
