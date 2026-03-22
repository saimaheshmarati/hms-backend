package com.hms.hospital.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hms.hospital.entity.Patient;
import java.util.Optional;

public interface PatientRepository extends JpaRepository<Patient, Long> {
    Optional<Patient> findByEmail(String email);
}