package com.hms.hospital.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hms.hospital.entity.Doctor;

import java.util.List;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {

    // 🔍 Search by specialization
    List<Doctor> findBySpecializationIgnoreCase(String specialization);

    // 💰 Filter by fee
    List<Doctor> findByConsultationFeeLessThanEqual(double fee);

    // 🔥 Combined filter
    List<Doctor> findBySpecializationIgnoreCaseAndConsultationFeeLessThanEqual(
            String specialization, double fee);
}