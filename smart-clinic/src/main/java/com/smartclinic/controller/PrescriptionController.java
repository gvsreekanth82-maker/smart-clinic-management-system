package com.smartclinic.controller;


import com.smartclinic.dto.PrescriptionDTO;
import com.smartclinic.entity.Prescription;
import com.smartclinic.service.PrescriptionService;
import com.smartclinic.service.TokenService;


import jakarta.validation.Valid;


import lombok.RequiredArgsConstructor;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.HashMap;
import java.util.Map;



@RestController
@RequestMapping("/api/prescription")
@RequiredArgsConstructor
@CrossOrigin
public class PrescriptionController {


    private final PrescriptionService prescriptionService;

    private final TokenService tokenService;




    @PostMapping("/{token}")
    public ResponseEntity<Map<String,String>> savePrescription(

            @PathVariable String token,

            @Valid @RequestBody PrescriptionDTO dto){



        Map<String,String> response =
                new HashMap<>();



        if(!tokenService.validateToken(token)){


            response.put(
                    "message",
                    "Invalid token");


            return ResponseEntity
                    .status(401)
                    .body(response);

        }



        prescriptionService.savePrescription(dto);



        response.put(
                "message",
                "Prescription saved successfully");


        return ResponseEntity.ok(response);

    }

}