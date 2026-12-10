package com.example.fittrack.core.service.model.trainer;

public record TrainerRegistrationResult(
        boolean created,
        String reason,
        TrainerView trainerView
)
{
    public static TrainerRegistrationResult success(final TrainerView trainerView) {
        if (trainerView == null) throw new NullPointerException();
        return new TrainerRegistrationResult(true, null, trainerView);
    }

    public static TrainerRegistrationResult fail(final String reason) {
        if (reason == null) throw new NullPointerException();
        if (reason.isBlank()) throw new IllegalArgumentException();
        return new TrainerRegistrationResult(false, reason, null);
    }
}
