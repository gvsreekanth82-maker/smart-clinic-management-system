package com.smartclinic.service;

import com.smartclinic.dto.PrescriptionDTO;
import com.smartclinic.entity.Prescription;

public interface PrescriptionService {

    Prescription savePrescription(
            PrescriptionDTO prescriptionDTO);

    Prescription getPrescription(
            Long appointmentId);
}