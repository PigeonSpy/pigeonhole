package com.lifeinvader.lifeinvader.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ProfileController {
    public ProfileController(){

    }
    @GetMapping("/profile")
    public String goProfile(Model model){
        return "profile";
    }
    @GetMapping("/stalking")
    public String goStalking(Model model){
        return "stalking";
    }
}
