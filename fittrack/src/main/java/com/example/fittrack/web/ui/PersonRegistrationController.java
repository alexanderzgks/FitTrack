package com.example.fittrack.web.ui;

import com.example.fittrack.core.model.enums.PersonType;
import com.example.fittrack.core.service.PersonRegistrationService;
import com.example.fittrack.core.service.model.person.PersonRegistrationRequest;
import com.example.fittrack.core.service.model.person.PersonRegistrationResult;
import com.example.fittrack.core.service.model.person.PersonView;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * UI controller for sign up (step 1: personal info).
 */
@Controller
public class PersonRegistrationController {

    public static final String PENDING_PERSON_ID = "pendingPersonId";
    public static final String PENDING_PERSON_NAME = "pendingPersonName";

    private final PersonRegistrationService personRegistrationService;

    public PersonRegistrationController(final PersonRegistrationService personRegistrationService) {
        if (personRegistrationService == null) throw new NullPointerException();
        this.personRegistrationService = personRegistrationService;
    }

    @GetMapping("/register")
    public String showRegistrationForm(final Authentication authentication, final Model model) {
        if (AuthUtils.isAuthenticated(authentication)) {
            return "redirect:/profile";
        }
        // Initial data for the form (Client pre-selected, like the design).
        final PersonRegistrationRequest request = new PersonRegistrationRequest(
                PersonType.CLIENT, "", "", "", "", null, "", "", false);
        model.addAttribute("personRegistrationRequest", request);
        return "register";
    }

    @PostMapping("/register")
    public String handleFormSubmission(
            final Authentication authentication,
            @Valid @ModelAttribute("personRegistrationRequest") final PersonRegistrationRequest personRegistrationRequest,
            final BindingResult bindingResult, // MUST come immediately after the @Valid argument!
            final HttpSession session,
            final Model model
    ) {
        if (AuthUtils.isAuthenticated(authentication)) {
            return "redirect:/profile";
        }
        if (bindingResult.hasErrors()) {
            return "register";
        }
        final PersonRegistrationResult result = this.personRegistrationService.register(personRegistrationRequest);
        if (result.created()) {
            final PersonView person = result.personView();
            session.setAttribute(PENDING_PERSON_ID, person.personId());
            session.setAttribute(PENDING_PERSON_NAME, person.firstName() + " " + person.lastName());
            // step 2: profile details, different form per role
            return person.type() == PersonType.TRAINER
                    ? "redirect:/register/trainer"
                    : "redirect:/register/client";
        }
        model.addAttribute("errorMessage", result.reason());
        return "register";
    }
}
