package com.smartclinic.controller;


import com.smartclinic.dto.LoginRequestDTO;
import com.smartclinic.dto.LoginResponseDTO;
import com.smartclinic.entity.Doctor;
import com.smartclinic.service.AdminService;


import jakarta.validation.Valid;


import lombok.RequiredArgsConstructor;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
@CrossOrigin
public class AdminController {



    private final AdminService adminService;



    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(

            @Valid @RequestBody LoginRequestDTO request){


        return ResponseEntity.ok(

                adminService.login(request));

    }




    @PostMapping("/doctor")
    public ResponseEntity<Doctor> addDoctor(

            @RequestBody Doctor doctor){


        return ResponseEntity.ok(

                adminService.addDoctor(doctor));

    }



    @DeleteMapping("/doctor/{id}")
    public ResponseEntity<String> deleteDoctor(

            @PathVariable Long id){


        adminService.deleteDoctor(id);


        return ResponseEntity.ok(
                "Doctor deleted");

    }


}