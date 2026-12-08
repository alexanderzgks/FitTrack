package com.example.fittrack.core.service.model.person;

import com.example.fittrack.core.model.enums.PersonType;
import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

/**
 * DTO for the sign up form (step 1).
 */
public record PersonRegistrationRequest(
        @NotNull(message = "Please choose Client or Trainer")
        PersonType type,

        @NotBlank(message = "First name is required") @Size(max = 100)
        String firstName,

        @NotBlank(message = "Last name is required") @Size(max = 100)
        String lastName,

        @NotBlank(message = "Email is required") @Size(max = 100) @Email(message = "Invalid email address")
        String emailAddress,

        @NotBlank(message = "Mobile phone is required") @Size(max = 20)
        String mobilePhoneNumber,

        @NotNull(message = "Date of birth is required") @Past(message = "Date of birth must be in the past")
        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
        LocalDate dateOfBirth,

        @NotBlank(message = "Password is required")
        @Size(min = 8, max = 72, message = "Password must be 8-72 characters")
        @Pattern(regexp = ".*\\d.*", message = "Password must contain at least one number")
        String rawPassword,

        @NotBlank(message = "Please repeat your password")
        String confirmPassword,

        @NotNull(message = "You must accept the Terms and Privacy Policy")
        @AssertTrue(message = "You must accept the Terms and Privacy Policy")
        Boolean acceptTerms
) {}