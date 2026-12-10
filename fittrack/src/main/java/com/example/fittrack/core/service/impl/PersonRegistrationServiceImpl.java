package com.example.fittrack.core.service.impl;

import com.example.fittrack.core.model.Person;
import com.example.fittrack.core.model.enums.PersonType;
//import com.example.fittrack.core.port.PhoneNumberPort;
//import com.example.fittrack.core.port.SmsNotificationPort;
//import com.example.fittrack.core.port.dto.PhoneNumberValidationResult;
import com.example.fittrack.core.repository.PersonRepository;
import com.example.fittrack.core.service.PersonRegistrationService;
import com.example.fittrack.core.service.mapper.PersonMapper;
import com.example.fittrack.core.service.model.person.PersonRegistrationRequest;
import com.example.fittrack.core.service.model.person.PersonRegistrationResult;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.Period;

@Service
public class PersonRegistrationServiceImpl implements PersonRegistrationService {

    private static final Logger LOGGER = LoggerFactory.getLogger(PersonRegistrationServiceImpl.class);
    private static final int MIN_AGE = 16;
    private static final String DEFAULT_COUNTRY_CODE = "+30";

    private final PasswordEncoder passwordEncoder;
    private final PersonRepository personRepository;
    private final PersonMapper personMapper;
//    private final PhoneNumberPort phoneNumberPort;
//    private final SmsNotificationPort smsNotificationPort;

    public PersonRegistrationServiceImpl(final PasswordEncoder passwordEncoder,
                                         final PersonRepository personRepository,
                                         final PersonMapper personMapper
//                                         final PhoneNumberPort phoneNumberPort,
//                                         final SmsNotificationPort smsNotificationPort
    ) {
        if (passwordEncoder == null) throw new NullPointerException();
        if (personRepository == null) throw new NullPointerException();
        if (personMapper == null) throw new NullPointerException();
//        if (phoneNumberPort == null) throw new NullPointerException();
//        if (smsNotificationPort == null) throw new NullPointerException();
        this.passwordEncoder = passwordEncoder;
        this.personRepository = personRepository;
        this.personMapper = personMapper;
//        this.phoneNumberPort = phoneNumberPort;
//        this.smsNotificationPort = smsNotificationPort;
    }

    @Override
    @Transactional
    public PersonRegistrationResult register(final PersonRegistrationRequest request, final boolean notify) {
        if (request == null) throw new NullPointerException();

        // Unpack (we assume a valid request - @Valid already ran in the controller)
        // --------------------------------------------------

        final PersonType type = request.type();
        if (type != PersonType.CLIENT && type != PersonType.TRAINER) {
            return PersonRegistrationResult.fail("Please choose Client or Trainer");
        }
        final String firstName = request.firstName().strip();
        final String lastName = request.lastName().strip();
        final String emailAddress = request.emailAddress().strip().toLowerCase();
        final LocalDate dateOfBirth = request.dateOfBirth();
        final String rawPassword = request.rawPassword();

        // The form shows a fixed +30 prefix, so the user types only "69 1234 5678".
        String mobilePhoneNumber = request.mobilePhoneNumber().replaceAll("[\\s-]", "");
        if (!mobilePhoneNumber.startsWith("+")) {
            mobilePhoneNumber = DEFAULT_COUNTRY_CODE + mobilePhoneNumber;
        }

        // Passwords match
        // --------------------------------------------------

        if (!rawPassword.equals(request.confirmPassword())) {
            return PersonRegistrationResult.fail("Passwords do not match");
        }

        // Minimum age
        // --------------------------------------------------

        if (Period.between(dateOfBirth, LocalDate.now()).getYears() < MIN_AGE) {
            return PersonRegistrationResult.fail("You must be at least " + MIN_AGE + " years old");
        }

//        // Mobile phone number validation (external service)
//        // --------------------------------------------------
//
//        final PhoneNumberValidationResult phoneResult = this.phoneNumberPort.validate(mobilePhoneNumber);
//        if (!phoneResult.isValidMobile()) {
//            return PersonRegistrationResult.fail("Mobile Phone Number is not valid");
//        }
//        mobilePhoneNumber = phoneResult.e164();
//
//        // Uniqueness (including deactivated accounts)
//        // --------------------------------------------------
//
//        if (this.personRepository.countByEmailIncludingInactive(emailAddress) > 0) {
//            return PersonRegistrationResult.fail("Email Address already registered");
//        }
//        if (this.personRepository.countByMobileIncludingInactive(mobilePhoneNumber) > 0) {
//            return PersonRegistrationResult.fail("Mobile Phone Number already registered");
//        }

        // Instantiate & persist
        // --------------------------------------------------

        final String passwordHash = this.passwordEncoder.encode(rawPassword);

        // The constructor sets isActive = true; @PrePersist sets createdAt.
        Person person = new Person(
                firstName,
                lastName,
                emailAddress,
                mobilePhoneNumber,
                dateOfBirth,
                type,
                passwordHash
        );
        person = this.personRepository.save(person);

//        // Notify
//        // --------------------------------------------------
//
//        if (notify) {
//            final String content = String.format(
//                    "Welcome to FitTrack, %s! Use your email (%s) to log in.", firstName, emailAddress);
//            if (!this.smsNotificationPort.sendSms(mobilePhoneNumber, content)) {
//                LOGGER.warn("SMS send to {} failed!", mobilePhoneNumber);
//            }
//        }
//
//        // --------------------------------------------------

        return PersonRegistrationResult.success(this.personMapper.convertPersonToPersonView(person));
    }
}
