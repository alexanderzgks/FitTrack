package com.example.fittrack.web.ui;

import jakarta.servlet.http.HttpSession;
import org.springframework.ui.Model;

/**
 * Puts the name + initials of the person who is in the middle of sign up into the model,
 * for the top bar (they are not logged in yet, so we read it from the session).
 */
final class PendingPersonModel {

    private PendingPersonModel() {
        throw new UnsupportedOperationException();
    }

    static void addTo(final HttpSession session, final Model model) {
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
}
