package com.smartclinic.service.impl;


import com.smartclinic.dto.PrescriptionDTO;
import com.smartclinic.entity.*;
import com.smartclinic.repository.*;
import com.smartclinic.service.PrescriptionService;


import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class PrescriptionServiceImpl
        implements PrescriptionService {


    private final PrescriptionRepository prescriptionRepository;

    private final AppointmentRepository appointmentRepository;



    @Override
    public Prescription savePrescription(
            PrescriptionDTO dto){


        Appointment appointment =
                appointmentRepository
                        .findById(
                                dto.getAppointmentId())
                        .orElseThrow();



        Prescription prescription =
                Prescription.builder()

                        .appointment(appointment)

                        .medicines(
                                dto.getMedicines())

                        .instructions(
                                dto.getInstructions())

                        .build();



        return prescriptionRepository
                .save(prescription);

    }



    @Override
    public Prescription getPrescription(
            Long appointmentId){

        return prescriptionRepository
                .findAll()
                .stream()
                .filter(p ->
                        p.getAppointment()
                                .getId()
                                .equals(appointmentId))
                .findFirst()
                .orElse(null);

    }

}