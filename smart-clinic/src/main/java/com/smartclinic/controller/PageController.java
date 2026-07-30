package com.smartclinic.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {


    @GetMapping("/login")
    public String loginPage(){
        return "patient-login";
    }


    @GetMapping("/patient-dashboard")
    public String patientDashboard(){
        System.out.println("PATIENT DASHBOARD CONTROLLER CALLED");
        return "patient-dashboard";
    }


    @GetMapping("/doctor-dashboard")
    public String doctorDashboard(){
        return "doctor-dashboard";
    }




}