package com.example.fittrack.core.fixture;

import com.example.fittrack.core.model.Client;
import com.example.fittrack.core.model.Person;
import com.example.fittrack.core.model.enums.FitnessLevel;
import com.example.fittrack.core.model.enums.PersonType;
import com.example.fittrack.core.repository.ClientRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class FakeClient {

    private final static Logger LOGGER = LoggerFactory.getLogger(FakeClient.class);

    private final ClientRepository clientRepository;

    public FakeClient(ClientRepository clientRepository){
        this.clientRepository = clientRepository;
    }

    // Επιστρέφει ΜΟΝΟ τους clients που δημιουργήθηκαν τώρα
    public List<Client> created(List<Person> person){
        List<Client> clients = new ArrayList<>();
        for(Person p1 : person){
            // Client μόνο για USER (όχι TRAINER / ADMIN)
            if (p1.getType() != PersonType.CLIENT) {
                continue;
            }
            // Αν υπάρχει ήδη client για αυτό το person, μην τον ξαναφτιάξεις (uk_client_person_id)
            if (clientRepository.existsByPerson_PersonId(p1.getPersonId())) {
                continue;
            }
            Client fake = new Client();
            fake.setClientId(null);
            fake.setPerson(p1);
            fake.setHeight(1.80);
            fake.setFitnessLevel(FitnessLevel.BEGGINER);
            clients.add(fake);
        }
        clientRepository.saveAll(clients);

        LOGGER.info("{} Fake Clients have been created", clients.size());

        return clients;
    }

}
