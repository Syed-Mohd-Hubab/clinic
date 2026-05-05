package com.assessment.clinic.repository;

import com.assessment.clinic.entity.Patient;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface PatientRepository extends JpaRepository<Patient, Long> {
    Optional<Patient> findByEmail(String email);
    Optional<Patient> findByNationalId(String nationalId);

    @Override
    @EntityGraph(attributePaths = {"appointments", "appointments.doctor"})
    List<Patient> findAll();
}
