package com.smartclinic.service;

import com.smartclinic.dto.AppointmentDTO;
import com.smartclinic.entity.Appointment;

import java.time.LocalDate;
import java.util.List;

public interface AppointmentService {

    Appointment bookAppointment(AppointmentDTO appointmentDTO);

    List<Appointment> getDoctorAppointments(
            Long doctorId,
            LocalDate date);

    List<Appointment> getPatientAppointments(
            Long patientId);

    void cancelAppointment(Long id);
}