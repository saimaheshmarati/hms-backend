package com.hms.hospital.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hms.hospital.entity.Doctor;
import com.hms.hospital.repository.DoctorRepository;

import java.util.List;

@Service
public class DoctorService {

    @Autowired
    private DoctorRepository repo;

    // ➕ Add doctor
    public Doctor addDoctor(Doctor doctor) {
        return repo.save(doctor);
    }

    // 📋 Get all doctors
    public List<Doctor> getAllDoctors() {
        return repo.findAll();
    }

    // 🔍 Search by specialization
    public List<Doctor> searchBySpecialization(String specialization) {
        return repo.findBySpecializationIgnoreCase(specialization);
    }

    // 💰 Filter by consultation fee
    public List<Doctor> searchByFee(Double fee) {
        return repo.findByConsultationFeeLessThanEqual(fee);
    }

    // 🔥 Combined search (specialization + fee)
    public List<Doctor> searchBySpecializationAndFee(String specialization, Double fee) {
        return repo.findBySpecializationIgnoreCaseAndConsultationFeeLessThanEqual(
                specialization, fee);
    }
}