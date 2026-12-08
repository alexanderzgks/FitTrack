package com.example.fittrack.core.service.mapper;

import com.example.fittrack.core.model.Client;
import com.example.fittrack.core.service.model.client.ClientView;
import org.springframework.stereotype.Component;

@Component
public class ClientMapper {

    public ClientView convertClientToClientView(final Client client){
        if (client == null) throw new NullPointerException();
        return new ClientView(
                client.getClientId(),
                client.getHeight(),
                client.getFitnessLevel()
        );
    }

}
