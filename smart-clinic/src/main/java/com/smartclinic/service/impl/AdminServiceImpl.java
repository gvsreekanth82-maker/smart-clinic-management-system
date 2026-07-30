package com.smartclinic.service.impl;


import com.smartclinic.dto.*;
import com.smartclinic.entity.Doctor;
import com.smartclinic.repository.*;
import com.smartclinic.service.*;


import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class AdminServiceImpl
        implements AdminService {


    private final AdminRepository adminRepository;

    private final DoctorRepository doctorRepository;

    private final TokenService tokenService;



    @Override
    public LoginResponseDTO login(
            LoginRequestDTO request){


        return adminRepository
                .findByEmailAndPassword(
                        request.getEmail(),
                        request.getPassword())

                .map(admin ->
                        new LoginResponseDTO(
                                true,
                                "Login successful",
                                tokenService.generateToken(
                                        admin.getEmail()),admin.getId()))

                .orElse(
                        new LoginResponseDTO(
                                false,
                                "Invalid login",
                                null,null));

    }



    @Override
    public Doctor addDoctor(
            Doctor doctor){

        return doctorRepository.save(doctor);

    }



    @Override
    public void deleteDoctor(Long id){

        doctorRepository.deleteById(id);

    }

}