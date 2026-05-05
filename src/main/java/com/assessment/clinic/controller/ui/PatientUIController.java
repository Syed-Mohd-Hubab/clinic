package com.assessment.clinic.controller.ui;

import com.assessment.clinic.entity.Patient;
import com.assessment.clinic.service.PatientService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/ui/patients")
public class PatientUIController {
    @Autowired private PatientService patientService;

    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("patient", new Patient());
        // model.addAttribute("address", new Address());
        return "patient-register";
    }

    @PostMapping("/register")
    public String registerPatient(@Valid @ModelAttribute("patient") Patient patient,
                                  BindingResult result, Model model) {
        if (result.hasErrors()) return "patient-register";
        // patient.setAddress(address);
        try {
            patientService.registerPatient(patient);
            model.addAttribute("success", "Patient registered successfully");
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            return "patient-register";
        }
        return listPatients(model);
    }

    @GetMapping("/list")
    public String listPatients(Model model) {
        model.addAttribute("patients", patientService.getAllPatients());
        return "patient-list";
    }
}
