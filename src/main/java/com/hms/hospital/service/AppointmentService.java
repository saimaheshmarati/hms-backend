package com.hms.hospital.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hms.hospital.entity.*;
import com.hms.hospital.repository.*;

import java.util.List;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository appointmentRepo;

    @Autowired
    private DoctorRepository doctorRepo;

    @Autowired
    private PatientRepository patientRepo;

    public Appointment bookAppointment(Long patientId, Long doctorId, String date, String time) {

        // 🔥 Check doctor exists
        Doctor doctor = doctorRepo.findById(doctorId)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        Patient patient = patientRepo.findById(patientId)
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        // 🔥 Prevent double booking
        List<Appointment> existing = appointmentRepo
                .findByDoctorIdAndDateAndTime(doctorId, date, time);

        if (!existing.isEmpty()) {
            throw new RuntimeException("Slot already booked!");
        }

        // 🔥 Create appointment
        Appointment appt = new Appointment();
        appt.setDoctor(doctor);
        appt.setPatient(patient);
        appt.setDate(date);
        appt.setTime(time);
        appt.setStatus("BOOKED");

        return appointmentRepo.save(appt);
    }

    public List<Appointment> getAllAppointments() {
        return appointmentRepo.findAll();
    }
}