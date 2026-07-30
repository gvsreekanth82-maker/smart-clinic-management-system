package com.smartclinic.dto;

import lombok.Data;

@Data
public class DoctorDTO {

    private String name;

    private String speciality;

    private String email;

    private String phone;

    private String qualification;

    private Integer experience;
}