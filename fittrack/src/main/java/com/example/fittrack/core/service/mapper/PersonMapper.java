package com.example.fittrack.core.service.mapper;

import com.example.fittrack.core.model.Person;
import com.example.fittrack.core.service.model.person.PersonView;
import org.springframework.stereotype.Component;

@Component
public class PersonMapper {

    public PersonView convertPersonToPersonView(final Person person) {
        if (person == null) return null;
        return new PersonView(
                person.getPersonId(),
                person.getFirstName(),
                person.getLastName(),
                person.getEmailAddress(),
                person.getMobilePhoneNumber(),
                person.getDateOfBirth(),
                person.getType()
        );
    }
}