package com.smartclinic.controller;


import com.smartclinic.dto.LoginRequestDTO;
import com.smartclinic.dto.LoginResponseDTO;
import com.smartclinic.entity.Patient;
import com.smartclinic.service.PatientService;


import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;



@RestController
@RequestMapping("/api/patient")
@RequiredArgsConstructor
@CrossOrigin
public class PatientController {



    private final PatientService patientService;



    @PostMapping("/register")
    public ResponseEntity<Patient> register(

            @Valid @RequestBody Patient patient){


        return ResponseEntity.ok(

                patientService.register(patient));

    }





    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(

            @Valid @RequestBody LoginRequestDTO request){


        return ResponseEntity.ok(

                patientService.login(request));

    }





    @GetMapping("/{id}")
    public ResponseEntity<Patient> getPatient(

            @PathVariable Long id){


        return ResponseEntity.ok(

                patientService.getPatient(id));

    }

}