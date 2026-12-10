package com.example.fittrack.web.ui;

import com.example.fittrack.core.model.enums.Speciality;
import com.example.fittrack.core.service.TrainerRegistrationService;
import com.example.fittrack.core.service.model.trainer.TrainerRegistrationRequest;
import com.example.fittrack.core.service.model.trainer.TrainerRegistrationResult;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.Set;

/**
 * UI controller for sign up (step 2 for trainers: bio, city, years of experience, specialities).
 */
@Controller
public class TrainerRegistrationController {

    private final TrainerRegistrationService trainerRegistrationService;

    public TrainerRegistrationController(final TrainerRegistrationService trainerRegistrationService) {
        if (trainerRegistrationService == null) throw new NullPointerException();
        this.trainerRegistrationService = trainerRegistrationService;
    }

    /** Runs before every handler of this controller: data that the page always needs. */
    @ModelAttribute
    public void addCommonAttributes(final HttpSession session, final Model model) {
        PendingPersonModel.addTo(session, model);
        model.addAttribute("allSpecialities", Speciality.values());
    }

    @GetMapping("/register/trainer")
    public String showTrainerForm(final HttpSession session, final Model model) {
        if (session.getAttribute(PersonRegistrationController.PENDING_PERSON_ID) == null) {
            return "redirect:/register"; // δεν έχει περάσει από το βήμα 1
        }
        model.addAttribute("trainerRegistrationRequest",
                new TrainerRegistrationRequest("", "", 0, Set.of()));
        return "register-trainer";
    }

    @PostMapping("/register/trainer")
    public String handleTrainerForm(
            @Valid @ModelAttribute("trainerRegistrationRequest") final TrainerRegistrationRequest request,
            final BindingResult bindingResult, // MUST come immediately after the @Valid argument!
            final HttpSession session,
            final Model model
    ) {
        final Long personId = (Long) session.getAttribute(PersonRegistrationController.PENDING_PERSON_ID);
        if (personId == null) {
            return "redirect:/register";
        }
        if (bindingResult.hasErrors()) {
            return "register-trainer";
        }

        final TrainerRegistrationResult result = this.trainerRegistrationService.register(personId, request);

        if (result.created()) {
            session.removeAttribute(PersonRegistrationController.PENDING_PERSON_ID); // τελείωσε η εγγραφή
            session.removeAttribute(PersonRegistrationController.PENDING_PERSON_NAME);
            return "redirect:/login";
        }
        model.addAttribute("errorMessage", result.reason());
        return "register-trainer";
    }
}
