package com.example.fittrack.core.service.model.client;

import com.example.fittrack.core.model.enums.FitnessLevel;

public record ClientView(
        long clientId,
        double height,
        FitnessLevel fitnessLevel
)
{ }
