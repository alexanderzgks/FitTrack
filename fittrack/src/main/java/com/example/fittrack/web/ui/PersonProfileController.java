package com.example.fittrack.web.ui;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PersonProfileController {

    @GetMapping("/profile")
    public String showProfile(){
        return "profile";
    }
}
