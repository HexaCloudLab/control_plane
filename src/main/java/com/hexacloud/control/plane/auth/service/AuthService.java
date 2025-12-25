package com.hexacloud.control.plane.auth.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.hexacloud.control.plane.auth.DTOs.DTOLogin;
import com.hexacloud.control.plane.auth.model.AuthSession;
import com.hexacloud.control.plane.auth.repository.AuthRepo;
import com.hexacloud.control.plane.auth.security.JwtService;
import com.hexacloud.control.plane.exceptions.InvalidCredentialException;
import com.hexacloud.control.plane.users.model.UsersModel;
import com.hexacloud.control.plane.users.service.UserService;

@Service
public class AuthService {
    private final Long TIME_MS = 30L * 24 * 60 * 60 * 1000;
    private final AuthRepo authResporitory;
    private final UserService userService;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    AuthService(AuthRepo repo, UserService userService, JwtService jwtService, PasswordEncoder passwordEncoder) {
        this.authResporitory = repo;
        this.userService = userService;
        this.jwtService = jwtService;
        this.passwordEncoder = passwordEncoder;
    }


    public String login(DTOLogin login) {

        UsersModel user = userService.getByEmail(login.getEmail());

        if(user == null) {
            throw new InvalidCredentialException();
        }

        if(!passwordEncoder.matches(login.getPassword(), user.getPaswordHash())) {
            throw new InvalidCredentialException();
        }

        // JWT
        String accesToken = jwtService.generateToken(user.getId());

        // Session
        AuthSession session = new AuthSession();
        session.setUser(user);
        session.setExpiresAt(System.currentTimeMillis() + TIME_MS);
        authResporitory.save(session);

        return accesToken;

    }

    
}
