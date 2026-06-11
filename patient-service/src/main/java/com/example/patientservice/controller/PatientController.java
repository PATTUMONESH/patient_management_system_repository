package com.example.patientservice.controller;


import com.example.patientservice.dto.PatientRequestDto;
import com.example.patientservice.dto.PatientResponseDto;
import com.example.patientservice.service.PatientService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.groups.Default;
import lombok.Builder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/patient")
public class PatientController {

    @Autowired
    private PatientService patientService;

    @GetMapping("/getAllPatients")
    public ResponseEntity<List<PatientResponseDto>> findAll(){
        List<PatientResponseDto> allPatients = patientService.getAllPatients();
        return ResponseEntity.ok().body(allPatients);

    }
    @PostMapping("/addPatients")
   public ResponseEntity<PatientResponseDto> createPatient(@Valid @RequestBody PatientRequestDto patientRequestDto){

        PatientResponseDto patient = patientService.createPatient(patientRequestDto);
        return ResponseEntity.ok().body(patient);
    }

    @PutMapping("/updatePatient")
    public ResponseEntity<PatientResponseDto> updatePatient(@RequestParam UUID id,@Validated({Default.class}) @RequestBody PatientRequestDto patientRequestDto){

        PatientResponseDto patientResponseDto = patientService.updatePatient(id, patientRequestDto);

        return ResponseEntity.ok().body(patientResponseDto);


    }





}
