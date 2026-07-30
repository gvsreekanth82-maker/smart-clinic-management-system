package com.smartclinic.service.impl;

import com.smartclinic.dto.LoginRequestDTO;
import com.smartclinic.dto.LoginResponseDTO;
import com.smartclinic.entity.Doctor;
import com.smartclinic.repository.DoctorRepository;
import com.smartclinic.service.DoctorService;
import com.smartclinic.service.TokenService;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DoctorServiceImpl implements DoctorService {


    private final DoctorRepository doctorRepository;

    private final TokenService tokenService;


    @Override
    public List<String> getAvailableSlots(Long doctorId, LocalDate date) {

        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() ->
                        new RuntimeException("Doctor not found"));

        return doctor.getAvailableTimes();
    }


    @Override
    public LoginResponseDTO validateLogin(
            LoginRequestDTO loginRequest) {


        Doctor doctor =
                doctorRepository
                        .findByEmailAndPassword(
                                loginRequest.getEmail(),
                                loginRequest.getPassword())
                        .orElse(null);


        if(doctor == null){

            return new LoginResponseDTO(
                    false,
                    "Invalid credentials",
                    null,null);
        }


        String token =
                tokenService.generateToken(
                        doctor.getEmail());


        return new LoginResponseDTO(
                true,
                "Login successful",
                token,doctor.getId());
    }


    @Override
    public List<Doctor> getAllDoctors(){

        return doctorRepository.findAll();

    }


    @Override
    public List<Doctor> getDoctorsBySpeciality(
            String speciality){

        return doctorRepository
                .findBySpecialityIgnoreCase(
                        speciality);
    }


    @Override
    public List<Doctor> searchDoctors(
            String name){

        return doctorRepository
                .findByNameContainingIgnoreCase(
                        name);
    }
    @Override
    public List<Doctor> searchByName(String name){

        return doctorRepository
                .findByNameContainingIgnoreCase(name);

    }

}