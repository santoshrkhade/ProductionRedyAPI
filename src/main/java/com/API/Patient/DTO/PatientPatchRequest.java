package com.API.Patient.DTO;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public record PatientPatchRequest(
        @Size(min = 2, max = 120, message = "Full name must be between 2 and 120 characters")
        String fullName,

        @Past(message = "Date of birth must be in the past")
        LocalDate dateOfBirth,

        @Pattern(regexp = "^(?i)(MALE|FEMALE|OTHER)$", message = "Gender must be MALE, FEMALE, or OTHER")
        String gender,

        @Pattern(regexp = "^[+]?[0-9\\-\\s]{7,20}$", message = "Invalid phone number format")
        String phone,

        @Email(message = "Invalid email format")
        @Size(max = 120, message = "Email must be at most 120 characters")
        String email
) {}
