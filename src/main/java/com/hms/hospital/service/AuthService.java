package com.hms.hospital.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.hms.hospital.entity.Patient;
import com.hms.hospital.repository.PatientRepository;

@Service
public class AuthService {

    @Autowired
    private PatientRepository repo;

    @Autowired
    private PasswordEncoder encoder;

    public Patient register(Patient patient) {

        patient.setRole("PATIENT");

        // 🔥 Encrypt password
        patient.setPassword(encoder.encode(patient.getPassword()));

        return repo.save(patient);
    }

    public Patient login(String email, String password) {

        Patient p = repo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!encoder.matches(password, p.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        return p;
    }
}