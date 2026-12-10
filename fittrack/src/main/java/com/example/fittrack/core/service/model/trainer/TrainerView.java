package com.example.fittrack.core.service.model.trainer;

import com.example.fittrack.core.model.enums.Speciality;

import java.util.Set;

public record TrainerView(
        long trainerId,
        String bio,
        String city,
        int yearsExperience,
        Set<Speciality> specialities
)
{ }
