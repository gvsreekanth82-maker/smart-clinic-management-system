package com.smartclinic.dto;

import lombok.Data;

@Data
public class PatientDTO {

    private String name;

    private String email;

    private String phone;

    private Integer age;

    private String gender;

    private String address;
}