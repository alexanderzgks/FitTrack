package com.example.fittrack.core.service.impl;


import com.example.fittrack.core.model.Client;
import com.example.fittrack.core.model.Goal;
import com.example.fittrack.core.model.Person;
import com.example.fittrack.core.model.enums.GoalStatus;
import com.example.fittrack.core.model.enums.PersonType;
import com.example.fittrack.core.repository.ClientRepository;
import com.example.fittrack.core.repository.GoalRepository;
import com.example.fittrack.core.repository.PersonRepository;
import com.example.fittrack.core.service.ClientRegistrationService;
import com.example.fittrack.core.service.mapper.ClientMapper;
import com.example.fittrack.core.service.model.client.ClientRegistrationRequest;
import com.example.fittrack.core.service.model.client.ClientRegistrationResult;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class ClientRegistrationServiceImpl implements ClientRegistrationService {

    private final PersonRepository personRepository;
    private final ClientRepository clientRepository;
    private final GoalRepository goalRepository;
    private final ClientMapper clientMapper;

    public ClientRegistrationServiceImpl(
            final PersonRepository personRepository,
            final ClientRepository clientRepository,
            final GoalRepository goalRepository,
            final ClientMapper clientMapper
    ){
        this.personRepository = personRepository;
        this.clientRepository = clientRepository;
        this.goalRepository = goalRepository;
        this.clientMapper = clientMapper;
    }

    @Override
    @Transactional
    public ClientRegistrationResult register(final Long personId, final ClientRegistrationRequest clientRegistrationRequest){
        if(personId == null) throw new NullPointerException();
        if(clientRegistrationRequest == null) throw new NullPointerException();

        final Person person = personRepository.findById(personId).orElse(null);
        if(person == null){
            return ClientRegistrationResult.fail("Not Found");
        }
        if(person.getType() != PersonType.CLIENT){
            return ClientRegistrationResult.fail("Person is not Client");
        }
        if (this.clientRepository.existsById(personId)) {
            return ClientRegistrationResult.fail("Client profile already exists");
        }

        Client client = new Client(person, clientRegistrationRequest.height(), clientRegistrationRequest.fitnessLevel());
        client = this.clientRepository.save(client);

        // Optional first goal. Status is always set by the system (Active = WORKING_ON).
        if (clientRegistrationRequest.addGoal()) {
            final Goal goal = new Goal(
                    client,
                    clientRegistrationRequest.goalTitle().strip(),
                    clientRegistrationRequest.goalDescription(),
                    GoalStatus.WORKING_ON
            );
            goal.setTargetDate(clientRegistrationRequest.goalTargetDate());
            this.goalRepository.save(goal);
        }

        return ClientRegistrationResult.success(this.clientMapper.convertClientToClientView(client));

    }


}
