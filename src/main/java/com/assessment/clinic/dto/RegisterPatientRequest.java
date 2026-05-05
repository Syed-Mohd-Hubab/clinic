package com.assessment.clinic.dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import java.time.LocalDate;

@Data
public class RegisterPatientRequest {
    @NotBlank private String fullNameEn;
    @NotBlank private String fullNameAr;
    @Email @NotBlank private String email;
    @NotBlank private String mobileNumber;
    @Past private LocalDate dateOfBirth;
    @NotBlank private String nationalId;
    @NotNull private String address;

}
