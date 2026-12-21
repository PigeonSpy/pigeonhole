package com.lifeinvader.lifeinvader.controller;

import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.lifeinvader.lifeinvader.model.Profile;
import com.lifeinvader.lifeinvader.service.ProfileService;
import com.lifeinvader.lifeinvader.service.ProfileServiceImpl;

@Controller
@RequestMapping("")
public class HomepageController {
    private final ProfileServiceImpl profileService;

    public HomepageController(ProfileServiceImpl profileService){
        this.profileService = profileService;
    }

    @GetMapping()
    public String homepage(){
        return "profile";
    }

    @GetMapping("/profiles/{id}")
    public String getProfile(@PathVariable("id") Long id, Model model){
        Optional<Profile> profile = profileService.getProfileById(id);

        if (profile.isPresent()){
            model.addAttribute("profile", profile.get());
        } else {
            model.addAttribute("errorMessage", "The requested profile does not exist!");
        }
        return "profile";
    }
}
