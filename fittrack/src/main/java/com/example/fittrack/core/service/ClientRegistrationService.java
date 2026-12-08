package com.example.fittrack.core.service;

import com.example.fittrack.core.service.model.client.ClientRegistrationRequest;
import com.example.fittrack.core.service.model.client.ClientRegistrationResult;

public interface ClientRegistrationService {

    ClientRegistrationResult register(final Long personId,final ClientRegistrationRequest request);

}
