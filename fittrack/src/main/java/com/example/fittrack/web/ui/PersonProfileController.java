package com.example.fittrack.web.ui;

import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;

@Component
public class PersonProfileController {

    @GetMapping("/profile")
    public String showProfile(){
        return "profile";
    }
}
