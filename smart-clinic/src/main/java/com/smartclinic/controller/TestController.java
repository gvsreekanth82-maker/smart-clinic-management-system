package com.smartclinic.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/test")
public class TestController {


    @GetMapping
    public String test(){

        return "Smart Clinic Backend Running Successfully";

    }
}