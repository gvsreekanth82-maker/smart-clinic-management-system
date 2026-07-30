package com.smartclinic.controller;


import com.smartclinic.dto.AppointmentDTO;
import com.smartclinic.entity.Appointment;
import com.smartclinic.service.AppointmentService;


import jakarta.validation.Valid;


import lombok.RequiredArgsConstructor;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.time.LocalDate;
import java.util.List;



@RestController
@RequestMapping("/api/appointment")
@RequiredArgsConstructor
@CrossOrigin
public class AppointmentController {



    private final AppointmentService appointmentService;




    @PostMapping("/book")
    public ResponseEntity<Appointment> book(

            @Valid @RequestBody AppointmentDTO dto){


        return ResponseEntity.ok(

                appointmentService.bookAppointment(dto));

    }





    @GetMapping("/doctor/{doctorId}/{date}")
    public ResponseEntity<List<Appointment>> doctorAppointments(

            @PathVariable Long doctorId,

            @PathVariable String date){



        return ResponseEntity.ok(

                appointmentService
                        .getDoctorAppointments(

                                doctorId,

                                LocalDate.parse(date)));

    }






    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<Appointment>> patientAppointments(

            @PathVariable Long patientId){


        return ResponseEntity.ok(

                appointmentService
                        .getPatientAppointments(patientId));

    }

}