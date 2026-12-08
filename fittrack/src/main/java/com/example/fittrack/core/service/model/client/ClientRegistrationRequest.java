package com.example.fittrack.core.service.model.client;

import com.example.fittrack.core.model.enums.FitnessLevel;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

/**
 * DTO for the sign up form (step 2: client profile + optional first goal).
 */
public record ClientRegistrationRequest(
        // Double (όχι double): ένα άδειο πεδίο γίνεται null και πιάνεται από το @NotNull
        @NotNull(message = "Height is required")
        @DecimalMin(value = "50", message = "Height must be at least 50 cm")
        @DecimalMax(value = "260", message = "Height must be at most 260 cm")
        Double height,

        @NotNull(message = "Please choose Fitness Level")
        FitnessLevel fitnessLevel,

        // ---- Optional first goal (only used when addGoal = true) ----
        boolean addGoal,

        @Size(max = 255, message = "Goal title must be at most 255 characters")
        String goalTitle,

        @Size(max = 1000, message = "Description must be at most 1000 characters")
        String goalDescription,

        @Future(message = "Target date must be in the future")
        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
        LocalDate goalTargetDate
)
{ }
