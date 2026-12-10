package com.example.fittrack.core.fixture;

import com.example.fittrack.core.model.Person;
import com.example.fittrack.core.model.enums.PersonType;
import com.example.fittrack.core.repository.PersonRepository;
import com.github.javafaker.Faker;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Random;

@Component
public final class FakePerson {

    private final static Logger LOGGER = LoggerFactory.getLogger(FakePerson.class);

    private final PersonRepository personRepository;
    private final PasswordEncoder passwordEncoder;

    public FakePerson(final PersonRepository personRepository, final PasswordEncoder passwordEncoder) {
        this.personRepository = personRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<Person> run() {
        final long peopleCount = this.personRepository.count();
        if (peopleCount > 0) {
            List<Person> p = personRepository.findAll();
            return p;
        }

        final Faker fakeValuesGenerator = new Faker(new Locale("en-US"), new Random(42));

        final int usersToCreate = 10;
        final int trainersToCreate = 5;
        final int adminToCreate = 1;

        final int all = usersToCreate + trainersToCreate;

        List<Person> personList = new ArrayList<>();

        for (int i=0; i<all; i++) {
            Person person = new Person();
            person.setPersonId(null);
            person.setFirstName(fakeValuesGenerator.name().firstName());
            person.setLastName(fakeValuesGenerator.name().lastName());
            person.setEmailAddress(i + "@gmail.com");
            person.setMobilePhoneNumber(fakeValuesGenerator.phoneNumber().cellPhone());
            person.setDateOfBirth(fakeValuesGenerator.date().birthday(18, 65)
                    .toInstant().atZone(ZoneId.systemDefault()).toLocalDate());
            if (i < usersToCreate) {
                person.setType(PersonType.CLIENT);
            } else {
                person.setType(PersonType.TRAINER);
            }
            person.setPasswordHash(passwordEncoder.encode("FAKE_PASSWORD"));
            person.setIsActive(true);
            this.personRepository.save(person);
            personList.add(person);
        }

        for (int i=0; i<adminToCreate; i++) {
            Person person = new Person();
            person.setPersonId(null);
            person.setFirstName("admin");
            person.setLastName("admin");
            person.setEmailAddress("admin" + "@gmail.com");
            person.setMobilePhoneNumber(fakeValuesGenerator.phoneNumber().cellPhone());
            person.setDateOfBirth(LocalDate.of(1990, 1, 1));
            person.setType(PersonType.ADMIN);
            person.setPasswordHash(passwordEncoder.encode("ADMIN_PASSWORD"));
            person.setIsActive(true);
            this.personRepository.save(person);
            personList.add(person);
        }

        LOGGER.info("{} USERS created", usersToCreate);
        LOGGER.info("{} TRAINERS created", trainersToCreate);
        LOGGER.info("{} ADMIN created", adminToCreate);

        return personList;
    }
}
