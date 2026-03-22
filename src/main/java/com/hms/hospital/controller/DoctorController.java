package com.hms.hospital.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.hms.hospital.entity.Doctor;
import com.hms.hospital.service.DoctorService;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/doctors")
public class DoctorController {

    @Autowired
    private DoctorService service;

    // ➕ Add doctor (ADMIN only)
    @PostMapping
    public Doctor addDoctor(@RequestBody Doctor doctor) {
        return service.addDoctor(doctor);
    }

    // 📋 Get all doctors
    @GetMapping
    public List<Doctor> getAllDoctors() {
        return service.getAllDoctors();
    }

    // 🔍 SEARCH + FILTER API (VERY IMPORTANT 🔥)
    @GetMapping("/search")
    public List<Doctor> searchDoctors(
            @RequestParam(required = false) String specialization,
            @RequestParam(required = false) Double fee) {

        if (specialization != null && fee != null) {
            return service.searchBySpecializationAndFee(specialization, fee);
        } 
        else if (specialization != null) {
            return service.searchBySpecialization(specialization);
        } 
        else if (fee != null) {
            return service.searchByFee(fee);
        } 
        else {
            return service.getAllDoctors();
        }
    }

}