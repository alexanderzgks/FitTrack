package com.example.fittrack.web.ui;

import com.example.fittrack.core.service.ClientRegistrationService;
import com.example.fittrack.core.service.model.client.ClientRegistrationRequest;
import com.example.fittrack.core.service.model.client.ClientRegistrationResult;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * UI controller for sign up (step 2 for clients: height, fitness level, optional first goal).
 */
@Controller
public class ClientRegistrationController {

    private final ClientRegistrationService clientRegistrationService;

    public ClientRegistrationController(final ClientRegistrationService clientRegistrationService){
        if( clientRegistrationService == null) throw new NullPointerException();
        this.clientRegistrationService = clientRegistrationService;
    }

    /** Name + initials for the top bar (the person is not logged in yet, so we read it from the session). */
    @ModelAttribute
    public void addPendingPerson(final HttpSession session, final Model model) {
        final Object name = session.getAttribute(PersonRegistrationController.PENDING_PERSON_NAME);
        if (name == null) return;
        final String fullName = name.toString().strip();
        final StringBuilder initials = new StringBuilder();
        for (final String part : fullName.split("\\s+")) {
            if (!part.isEmpty() && initials.length() < 2) initials.append(Character.toUpperCase(part.charAt(0)));
        }
        model.addAttribute("personName", fullName);
        model.addAttribute("personInitials", initials.toString());
    }

    @GetMapping("/register/client")
    public String showClientForm(final HttpSession session, final Model model) {
        if (session.getAttribute(PersonRegistrationController.PENDING_PERSON_ID) == null) {
            return "redirect:/register"; // δεν έχει περάσει από το βήμα 1
        }
        model.addAttribute("clientRegistrationRequest",
                new ClientRegistrationRequest(null, null, false, "", "", null));
        return "register-client";
    }

    @PostMapping("/register/client")
    public String handleClientForm(
            @Valid @ModelAttribute("clientRegistrationRequest") final ClientRegistrationRequest request,
            final BindingResult bindingResult,
            final HttpSession session,
            final Model model
    ) {

        final Long personId = (Long) session.getAttribute(PersonRegistrationController.PENDING_PERSON_ID);
        if (personId == null) {
            return "redirect:/register"; // δεν έχει περάσει από το βήμα 1
        }

        // Τα πεδία του goal είναι υποχρεωτικά μόνο όταν είναι ανοιχτό το toggle
        if (request.addGoal()) {
            if (request.goalTitle() == null || request.goalTitle().isBlank()) {
                bindingResult.rejectValue("goalTitle", "NotBlank", "Goal title is required");
            }
            if (request.goalTargetDate() == null && !bindingResult.hasFieldErrors("goalTargetDate")) {
                bindingResult.rejectValue("goalTargetDate", "NotNull", "Target date is required");
            }
        }

        if (bindingResult.hasErrors()) {
            return "register-client";
        }

        final ClientRegistrationResult result = this.clientRegistrationService.register(personId, request);

        if (result.created()) {
            session.removeAttribute(PersonRegistrationController.PENDING_PERSON_ID); // τελείωσε η εγγραφή
            session.removeAttribute(PersonRegistrationController.PENDING_PERSON_NAME);
            return "redirect:/login";
        }
        model.addAttribute("errorMessage", result.reason());
        return "register-client";
    }
}
