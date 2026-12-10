package com.example.fittrack.web.ui;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * UI controller for the public welcome page.
 */
@Controller
public class WelcomeController {

    @GetMapping("/")
    public String showHomepage(final Authentication authentication) {
        if (AuthUtils.isAuthenticated(authentication)) {
            return "redirect:/profile";
        }
        return "welcome";
    }
}
