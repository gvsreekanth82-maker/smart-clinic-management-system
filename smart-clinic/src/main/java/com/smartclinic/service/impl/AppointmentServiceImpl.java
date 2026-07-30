package com.smartclinic.service.impl;


import com.smartclinic.dto.AppointmentDTO;
import com.smartclinic.entity.*;
import com.smartclinic.repository.*;
import com.smartclinic.service.AppointmentService;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;


import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;


@Service
@RequiredArgsConstructor
public class AppointmentServiceImpl
        implements AppointmentService {


    private final AppointmentRepository appointmentRepository;

    private final DoctorRepository doctorRepository;

    private final PatientRepository patientRepository;



    @Override
    public Appointment bookAppointment(
            AppointmentDTO dto){


        Doctor doctor =
                doctorRepository.findById(
                                dto.getDoctorId())
                        .orElseThrow();


        Patient patient =
                patientRepository.findById(
                                dto.getPatientId())
                        .orElseThrow();



        Appointment appointment =
                Appointment.builder()

                        .doctor(doctor)

                        .patient(patient)

                        .appointmentTime(
                                dto.getAppointmentTime())

                        .symptoms(
                                dto.getSymptoms())

                        .status("BOOKED")

                        .build();



        return appointmentRepository.save(
                appointment);

    }




    @Override
    public List<Appointment> getDoctorAppointments(
            Long doctorId,
            LocalDate date){


        Doctor doctor =
                doctorRepository.findById(
                                doctorId)
                        .orElseThrow();



        LocalDateTime start =
                date.atStartOfDay();


        LocalDateTime end =
                date.plusDays(1)
                        .atStartOfDay();



        return appointmentRepository
                .findByDoctorAndAppointmentTimeBetween(
                        doctor,
                        start,
                        end);

    }





    @Override
    public List<Appointment> getPatientAppointments(
            Long patientId){


        Patient patient =
                patientRepository
                        .findById(patientId)
                        .orElseThrow();


        return appointmentRepository
                .findByPatient(patient);

    }




    @Override
    public void cancelAppointment(Long id){

        appointmentRepository.deleteById(id);

    }

}