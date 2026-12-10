package com.example.fittrack.core.service.impl;

import com.example.fittrack.core.model.Person;
import com.example.fittrack.core.model.Trainer;
import com.example.fittrack.core.model.enums.PersonType;
import com.example.fittrack.core.model.enums.Speciality;
import com.example.fittrack.core.repository.PersonRepository;
import com.example.fittrack.core.repository.TrainerRepository;
import com.example.fittrack.core.service.TrainerRegistrationService;
import com.example.fittrack.core.service.mapper.TrainerMapper;
import com.example.fittrack.core.service.model.trainer.TrainerRegistrationRequest;
import com.example.fittrack.core.service.model.trainer.TrainerRegistrationResult;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class TrainerRegistrationServiceImpl implements TrainerRegistrationService {

    private final PersonRepository personRepository;
    private final TrainerRepository trainerRepository;
    private final TrainerMapper trainerMapper;

    public TrainerRegistrationServiceImpl(
            final PersonRepository personRepository,
            final TrainerRepository trainerRepository,
            final TrainerMapper trainerMapper
    ) {
        this.personRepository = personRepository;
        this.trainerRepository = trainerRepository;
        this.trainerMapper = trainerMapper;
    }

    @Override
    @Transactional
    public TrainerRegistrationResult register(final Long personId, final TrainerRegistrationRequest request) {
        if (personId == null) throw new NullPointerException();
        if (request == null) throw new NullPointerException();

        final Person person = this.personRepository.findById(personId).orElse(null);
        if (person == null) {
            return TrainerRegistrationResult.fail("Not Found");
        }
        if (person.getType() != PersonType.TRAINER) {
            return TrainerRegistrationResult.fail("Person is not Trainer");
        }
        if (this.trainerRepository.existsById(personId)) {
            return TrainerRegistrationResult.fail("Trainer profile already exists");
        }

        Trainer trainer = new Trainer(person);
        trainer.setBio(request.bio().strip());
        trainer.setCity(request.city().strip());
        trainer.setYearsExperience(request.yearsExperience());
        for (final Speciality speciality : request.specialities()) {
            trainer.addSpeciality(speciality); // saved in the trainer_speciality table
        }
        trainer = this.trainerRepository.save(trainer);

        return TrainerRegistrationResult.success(this.trainerMapper.convertTrainerToTrainerView(trainer));
    }
}
