package com.assessment.clinic.init;

import com.assessment.clinic.entity.Doctor;
import com.assessment.clinic.entity.User;
import com.assessment.clinic.repository.DoctorRepository;
import com.assessment.clinic.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
    @Autowired private UserRepository userRepository;
    @Autowired private DoctorRepository doctorRepository;
    @Autowired private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (userRepository.findByUsername("admin").isEmpty()) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRole("ROLE_ADMIN");
            userRepository.save(admin);
        }
        if (doctorRepository.count() == 0) {
            Doctor d1 = new Doctor(null, "Dr. Ahmed", "د. أحمد", "Cardiology", 10, 30);
            Doctor d2 = new Doctor(null, "Dr. Fatima", "د. فاطمة", "Pediatrics", 8, 20);
            Doctor d3 = new Doctor(null, "Dr. Khalid", "د. خالد", "Orthopedics", 15, 45);
            doctorRepository.save(d1);
            doctorRepository.save(d2);
            doctorRepository.save(d3);
        }
    }
}