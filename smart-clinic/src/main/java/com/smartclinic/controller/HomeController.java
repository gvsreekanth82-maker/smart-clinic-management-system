package com.smartclinic.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {


    @GetMapping("/")
    public String home() {
        return "patient-login";
    }


    @GetMapping("/admin-login")
    public String adminLogin() {
        return "admin-login";
    }


    @GetMapping("/doctor-login")
    public String doctorLogin() {
        return "doctor-login";
    }


    @GetMapping("/patient-login")
    public String patientLogin() {
        return "patient-login";
    }

}