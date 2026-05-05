package com.assessment.clinic.controller.ui;

import com.assessment.clinic.dto.AppointmentRequest;
import com.assessment.clinic.service.AppointmentService;
import com.assessment.clinic.service.DoctorService;
import com.assessment.clinic.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/ui/appointments")
public class AppointmentUIController {
    @Autowired private AppointmentService appointmentService;
    @Autowired private PatientService patientService;
    @Autowired private DoctorService doctorService;

    @GetMapping("/schedule")
    public String showScheduleForm(Model model) {
        model.addAttribute("appointmentRequest", new AppointmentRequest());
        model.addAttribute("patients", patientService.getAllPatients());
        model.addAttribute("doctors", doctorService.getAllDoctors());
        return "schedule-appointment";
    }

    @PostMapping("/schedule")
    public String scheduleAppointment(@ModelAttribute AppointmentRequest request, Model model) {
        try {
            appointmentService.scheduleAppointment(request.getPatientId(), request.getDoctorId(),
                    request.getAppointmentDateTime(), request.getNotes());
            model.addAttribute("success", "Appointment scheduled successfully");
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
        }
        model.addAttribute("patients", patientService.getAllPatients());
        model.addAttribute("doctors", doctorService.getAllDoctors());
        return "schedule-appointment";
    }
}
