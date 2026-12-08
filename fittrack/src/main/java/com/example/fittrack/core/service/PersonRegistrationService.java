package com.example.fittrack.core.service;

import com.example.fittrack.core.service.model.person.PersonRegistrationRequest;
import com.example.fittrack.core.service.model.person.PersonRegistrationResult;

public interface PersonRegistrationService {

    PersonRegistrationResult register(final PersonRegistrationRequest request, final boolean notify);

    default PersonRegistrationResult register(final PersonRegistrationRequest request) {
        return this.register(request, true);
    }
}