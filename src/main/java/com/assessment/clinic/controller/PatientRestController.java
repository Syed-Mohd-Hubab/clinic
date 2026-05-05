package com.assessment.clinic.controller;

import com.assessment.clinic.dto.RegisterPatientRequest;
import com.assessment.clinic.entity.Patient;
import com.assessment.clinic.service.PatientService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/patients")
public class PatientRestController {
    @Autowired private PatientService patientService;

    @PostMapping("/register")
    public ResponseEntity<?> registerPatient(@Valid @RequestBody RegisterPatientRequest request) {
        Patient patient = new Patient();
        patient.setFullNameEn(request.getFullNameEn());
        patient.setFullNameAr(request.getFullNameAr());
        patient.setEmail(request.getEmail());
        patient.setMobileNumber(request.getMobileNumber());
        patient.setDateOfBirth(request.getDateOfBirth());
        patient.setNationalId(request.getNationalId());
        patient.setAddress(request.getAddress());
        Patient saved = patientService.registerPatient(patient);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping
    public List<Patient> getAllPatients() {
        return patientService.getAllPatients();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Patient> getPatient(@PathVariable Long id) {
        return patientService.getPatientById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
}
