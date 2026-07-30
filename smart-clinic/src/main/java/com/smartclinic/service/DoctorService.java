package com.smartclinic.service;

import com.smartclinic.dto.LoginRequestDTO;
import com.smartclinic.dto.LoginResponseDTO;
import com.smartclinic.entity.Doctor;

import java.time.LocalDate;
import java.util.List;

public interface DoctorService {
    List<Doctor> searchByName(String name);

    List<String> getAvailableSlots(Long doctorId, LocalDate date);

    LoginResponseDTO validateLogin(LoginRequestDTO loginRequest);

    List<Doctor> getAllDoctors();

    List<Doctor> getDoctorsBySpeciality(String speciality);

    List<Doctor> searchDoctors(String name);
}