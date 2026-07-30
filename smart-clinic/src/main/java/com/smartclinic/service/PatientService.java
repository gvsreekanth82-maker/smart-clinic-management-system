package com.smartclinic.service;

import com.smartclinic.dto.LoginRequestDTO;
import com.smartclinic.dto.LoginResponseDTO;
import com.smartclinic.entity.Patient;

import java.util.List;

public interface PatientService {

    Patient register(Patient patient);

    LoginResponseDTO login(LoginRequestDTO loginRequest);

    List<Patient> getAllPatients();

    Patient getPatient(Long id);
}