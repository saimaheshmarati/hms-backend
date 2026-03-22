package com.hms.hospital.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.hms.hospital.entity.Appointment;
import com.hms.hospital.service.AppointmentService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/appointments")
@CrossOrigin
public class AppointmentController {

    @Autowired
    private AppointmentService service;

    @PostMapping
    public Appointment book(@RequestBody Map<String, String> request) {

        Long patientId = Long.parseLong(request.get("patientId"));
        Long doctorId = Long.parseLong(request.get("doctorId"));
        String date = request.get("date");
        String time = request.get("time");

        return service.bookAppointment(patientId, doctorId, date, time);
    }

    @GetMapping
    public List<Appointment> getAll() {
        return service.getAllAppointments();
    }
}