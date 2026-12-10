package com.example.fittrack.core.service.model.trainer;

import com.example.fittrack.core.model.enums.Speciality;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import java.util.Set;

/**
 * DTO for the sign up form (step 2 for trainers).
 */
public record TrainerRegistrationRequest(

        @NotBlank(message = "Bio is required")
        @Size(max = 2000, message = "Bio must be at most 2000 characters")
        String bio,

        // @Size (not @DecimalMax): it limits the LENGTH of a String
        @NotBlank(message = "City is required")
        @Size(max = 100, message = "City must be at most 100 characters")
        String city,

        // Integer (not int): an empty field becomes null and @NotNull catches it.
        // @NotBlank works only on Strings.
        @NotNull(message = "Years of experience is required")
        @PositiveOrZero(message = "Years of experience cannot be negative")
        @Max(value = 70, message = "Years of experience must be at most 70")
        Integer yearsExperience,

        // Checked checkboxes with name="specialities" arrive as a Set
        @NotEmpty(message = "Choose at least one speciality")
        Set<Speciality> specialities
)
{ }
