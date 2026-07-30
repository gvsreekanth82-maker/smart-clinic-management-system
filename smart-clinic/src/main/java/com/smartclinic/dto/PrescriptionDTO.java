package com.smartclinic.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PrescriptionDTO {

    @NotNull
    private Long appointmentId;

    @NotBlank
    private String medicines;

    private String instructions;
}