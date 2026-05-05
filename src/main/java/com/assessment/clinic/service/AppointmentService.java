package com.assessment.clinic.service;

import com.assessment.clinic.entity.Appointment;
import com.assessment.clinic.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class AppointmentService {
    @Autowired private AppointmentRepository appointmentRepository;
    @Autowired private PatientService patientService;
    @Autowired private DoctorService doctorService;

    public Appointment scheduleAppointment(Long patientId, Long doctorId, String dateTimeStr, String notes) {
        var patient = patientService.getPatientById(patientId)
                .orElseThrow(() -> new RuntimeException("Patient not found"));
        var doctor = doctorService.getDoctorById(doctorId);
        Appointment appointment = new Appointment();
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        appointment.setAppointmentDateTime(LocalDateTime.parse(dateTimeStr));
        appointment.setStatus("SCHEDULED");
        appointment.setNotes(notes);
        return appointmentRepository.save(appointment);
    }

    public List<Appointment> getAppointmentsForPatient(Long patientId) {
        return appointmentRepository.findByPatientId(patientId);
    }
}
