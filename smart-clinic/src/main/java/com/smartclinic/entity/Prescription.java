package com.smartclinic.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "prescriptions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Prescription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String medicine;

    private String dosage;

    private String instructions;


    @ManyToOne
    private Doctor doctor;


    @ManyToOne
    private Patient patient;


    @OneToOne
    private Appointment appointment;

}