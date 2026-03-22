package com.hms.hospital.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.hms.hospital.entity.Patient;
import com.hms.hospital.service.AuthService;
import com.hms.hospital.security.JwtUtil;
import com.hms.hospital.dto.LoginRequest;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin
public class AuthController {

    @Autowired
    private AuthService service;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/register")
    public Patient register(@RequestBody Patient patient) {
        return service.register(patient);
    }

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody LoginRequest request) {

        Patient p = service.login(request.getEmail(), request.getPassword());

        String token = jwtUtil.generateToken(p.getEmail(), p.getRole());

        return Map.of(
                "token", token,
                "role", p.getRole(),
                "userId", p.getId()
        );
    }

}