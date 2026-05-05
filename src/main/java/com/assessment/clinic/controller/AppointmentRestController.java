package com.assessment.clinic.controller;

import com.assessment.clinic.dto.AppointmentRequest;
import com.assessment.clinic.entity.Appointment;
import com.assessment.clinic.service.AppointmentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentRestController {
    @Autowired private AppointmentService appointmentService;

    @PostMapping("/schedule")
    public ResponseEntity<?> scheduleAppointment(@Valid @RequestBody AppointmentRequest request) {
        Appointment appointment = appointmentService.scheduleAppointment(
                request.getPatientId(), request.getDoctorId(),
                request.getAppointmentDateTime(), request.getNotes());
        return ResponseEntity.status(HttpStatus.CREATED).body(appointment);
    }

    @GetMapping("/patient/{patientId}")
    public List<Appointment> getPatientAppointments(@PathVariable Long patientId) {
        return appointmentService.getAppointmentsForPatient(patientId);
    }
}
