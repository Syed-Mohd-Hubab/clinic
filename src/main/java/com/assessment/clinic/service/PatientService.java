package com.assessment.clinic.service;

import com.assessment.clinic.entity.Patient;
import com.assessment.clinic.repository.PatientRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
@Slf4j
@Service
public class PatientService {
    @Autowired private PatientRepository patientRepository;

    public Patient registerPatient(Patient patient) {
        log.info("Registering patient: " + patient);
        if (patientRepository.findByEmail(patient.getEmail()).isPresent())
            throw new RuntimeException("Email already exists");
        if (patientRepository.findByNationalId(patient.getNationalId()).isPresent())
            throw new RuntimeException("National ID already exists");
        return patientRepository.save(patient);
    }

    public List<Patient> getAllPatients() {
        return patientRepository.findAll(); // uses @EntityGraph
    }

    public Optional<Patient> getPatientById(Long id) {
        return patientRepository.findById(id);
    }
}