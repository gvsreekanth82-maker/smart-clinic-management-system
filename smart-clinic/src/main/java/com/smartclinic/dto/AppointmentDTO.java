package com.smartclinic.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class AppointmentDTO {

    @NotNull
    private Long doctorId;

    @NotNull
    private Long patientId;

    @Future
    @NotNull
    private LocalDateTime appointmentTime;

    private String symptoms;
}