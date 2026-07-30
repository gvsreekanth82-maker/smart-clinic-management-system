package com.smartclinic.controller;


import com.smartclinic.dto.LoginRequestDTO;
import com.smartclinic.dto.LoginResponseDTO;
import com.smartclinic.entity.Doctor;
import com.smartclinic.service.DoctorService;
import com.smartclinic.service.TokenService;


import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;



@RestController
@RequestMapping("/api/doctor")
@RequiredArgsConstructor
@CrossOrigin
public class DoctorController {


    private final DoctorService doctorService;

    private final TokenService tokenService;



    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(
            @Valid @RequestBody LoginRequestDTO request){


        return ResponseEntity.ok(
                doctorService.validateLogin(request)
        );
    }



    /*
       Required by assignment:

       /availability/{user}/{doctorId}/{date}/{token}

    */
    @GetMapping(
            "/availability/{user}/{doctorId}/{date}/{token}")
    public ResponseEntity<?> getAvailability(

            @PathVariable String user,

            @PathVariable Long doctorId,

            @PathVariable String date,

            @PathVariable String token){



        if(!tokenService.validateToken(token)){

            return ResponseEntity
                    .status(401)
                    .body("Invalid token");

        }



        List<String> slots =
                doctorService.getAvailableSlots(
                        doctorId,
                        LocalDate.parse(date));


        Map<String,Object> response =
                new HashMap<>();

        response.put("doctorId",doctorId);

        response.put("availableSlots",slots);


        return ResponseEntity.ok(response);

    }




    @GetMapping("/all")
    public ResponseEntity<List<Doctor>> getDoctors(){

        return ResponseEntity.ok(
                doctorService.getAllDoctors());

    }





    @GetMapping("/speciality/{speciality}")
    public ResponseEntity<List<Doctor>> getBySpeciality(

            @PathVariable String speciality){

        return ResponseEntity.ok(

                doctorService
                        .getDoctorsBySpeciality(speciality));

    }
    @GetMapping("/search/{name}")
    public ResponseEntity<List<Doctor>> searchByName(
            @PathVariable String name){

        return ResponseEntity.ok(
                doctorService.searchByName(name)
        );
    }

    @GetMapping("/dashboard/{doctorId}")
    public ResponseEntity<?> getDashboard(
            @PathVariable Long doctorId) {

        Map<String,Object> dashboard = new HashMap<>();

        dashboard.put("doctorId", doctorId);
        dashboard.put("message", "Doctor dashboard data");

        return ResponseEntity.ok(dashboard);
    }

}