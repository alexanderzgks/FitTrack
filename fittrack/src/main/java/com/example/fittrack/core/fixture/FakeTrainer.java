package com.example.fittrack.core.fixture;

import com.example.fittrack.core.model.Person;
import com.example.fittrack.core.model.Trainer;
import com.example.fittrack.core.model.enums.PersonType;
import com.example.fittrack.core.model.enums.Speciality;
import com.example.fittrack.core.repository.TrainerRepository;
import com.github.javafaker.Faker;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Random;

@Component
public final class FakeTrainer {

    private final static Logger LOGGER = LoggerFactory.getLogger(FakeTrainer.class);

    private final static String[] CITIES = {"Athens", "Thessaloniki", "Patras", "Heraklion", "Larissa"};

    private final TrainerRepository trainerRepository;

    public FakeTrainer(final TrainerRepository trainerRepository) {
        this.trainerRepository = trainerRepository;
    }

    // Επιστρέφει ΜΟΝΟ τους trainers που δημιουργήθηκαν τώρα
    public List<Trainer> create(final List<Person> people) {
        final Faker faker = new Faker(new Locale("en-US"), new Random(42));
        final Speciality[] allSpecialities = Speciality.values();

        List<Trainer> trainers = new ArrayList<>();
        int i = 0;
        for (Person p : people) {
            // Trainer μόνο για TRAINER
            if (p.getType() != PersonType.TRAINER) {
                continue;
            }
            // Αν υπάρχει ήδη trainer για αυτό το person, μην τον ξαναφτιάξεις
            if (trainerRepository.existsByPerson_PersonId(p.getPersonId())) {
                continue;
            }
            Trainer trainer = new Trainer(p);
            trainer.setBio(faker.lorem().sentence(15));
            trainer.setCity(CITIES[i % CITIES.length]);
            trainer.setYearsExperience(faker.number().numberBetween(1, 20));

            // 2 διαφορετικές ειδικότητες ανά trainer
            trainer.addSpeciality(allSpecialities[(i * 2) % allSpecialities.length]);
            trainer.addSpeciality(allSpecialities[(i * 2 + 1) % allSpecialities.length]);

            trainers.add(trainer);
            i++;
        }
        trainerRepository.saveAll(trainers);

        LOGGER.info("{} Fake Trainers have been created", trainers.size());

        return trainers;
    }
}
