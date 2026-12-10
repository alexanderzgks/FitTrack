package com.example.fittrack.core.service;

import com.example.fittrack.core.service.model.trainer.TrainerRegistrationRequest;
import com.example.fittrack.core.service.model.trainer.TrainerRegistrationResult;

public interface TrainerRegistrationService {

    TrainerRegistrationResult register(final Long personId, final TrainerRegistrationRequest request);

}
