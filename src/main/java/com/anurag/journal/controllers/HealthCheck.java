package com.anurag.journal.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthCheck {
    @GetMapping("/home")
    public String helthCheck(){

        return "This is your Health Check-Up: everything works fine";
    }

    @GetMapping("name")
    public String name(){
        return "Anurag Chaurasiya";
    }

}
