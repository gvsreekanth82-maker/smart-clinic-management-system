package com.smartclinic.service.impl;


import com.smartclinic.dto.*;
import com.smartclinic.entity.Patient;
import com.smartclinic.repository.PatientRepository;
import com.smartclinic.service.PatientService;
import com.smartclinic.service.TokenService;


import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;


import java.util.List;


@Service
@RequiredArgsConstructor
public class PatientServiceImpl
        implements PatientService {


    private final PatientRepository patientRepository;

    private final TokenService tokenService;



    @Override
    public Patient register(Patient patient){

        return patientRepository.save(patient);

    }



    @Override
    public LoginResponseDTO login(
            LoginRequestDTO request){


        Patient patient =
                patientRepository
                        .findByEmailAndPassword(
                                request.getEmail(),
                                request.getPassword())
                        .orElse(null);



        if(patient == null){

            return new LoginResponseDTO(
                    false,
                    "Invalid login",
                    null,null);

        }



        return new LoginResponseDTO(
                true,
                "Login successful",
                tokenService.generateToken(
                        patient.getEmail()),patient.getId());

    }



    @Override
    public List<Patient> getAllPatients(){

        return patientRepository.findAll();

    }



    @Override
    public Patient getPatient(Long id){

        return patientRepository
                .findById(id)
                .orElseThrow();

    }

}