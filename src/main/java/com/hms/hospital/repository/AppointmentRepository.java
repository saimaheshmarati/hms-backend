package com.hms.hospital.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hms.hospital.entity.Appointment;

import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    // To check double booking
    List<Appointment> findByDoctorIdAndDateAndTime(Long doctorId, String date, String time);
}