package com.smartclinic.service;

import com.smartclinic.dto.LoginRequestDTO;
import com.smartclinic.dto.LoginResponseDTO;
import com.smartclinic.entity.Doctor;

public interface AdminService {

    LoginResponseDTO login(LoginRequestDTO loginRequest);

    Doctor addDoctor(Doctor doctor);

    void deleteDoctor(Long id);
}