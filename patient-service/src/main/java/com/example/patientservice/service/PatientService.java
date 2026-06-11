package com.example.patientservice.service;


import com.example.patientservice.dto.PatientRequestDto;
import com.example.patientservice.dto.PatientResponseDto;
import com.example.patientservice.exception.EmailAlreadyFoundException;
import com.example.patientservice.exception.PatientNotFoundException;
import com.example.patientservice.mapper.PatientMapper;
import com.example.patientservice.model.Patient;
import com.example.patientservice.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;


@Service
public class PatientService{

    @Autowired
    private PatientRepository patientRepository;

    public List<PatientResponseDto> getAllPatients(){
        List<Patient> patients = patientRepository.findAll();

//        List<PatientResponseDto> patientResponseDtos=patients.stream()
//                .map(patient -> PatientMapper.toDto(patient)).toList();

//        List<PatientResponseDto> patientResponseDtos = patients.stream().map(PatientMapper::toDto).toList();
//        return patientResponseDtos;


        return patients.stream().map(PatientMapper::toDto).toList();

    }


    public PatientResponseDto createPatient(PatientRequestDto patientRequestDto){
        if(patientRepository.existsByEmail(patientRequestDto.getEmail()))
        {
            throw new EmailAlreadyFoundException("A patient with this email"+ "already exists" +
                    patientRequestDto.getEmail());
        }
        Patient newPatient=patientRepository.save(PatientMapper.toModel(patientRequestDto));
        return PatientMapper.toDto(newPatient);

    }

    public PatientResponseDto updatePatient(UUID id,PatientRequestDto patientRequestDto){

        Patient patient=patientRepository.findById(id).orElseThrow(()->new PatientNotFoundException("patient not found with this :"+id));

        if(patientRepository.existsByEmail(patientRequestDto.getEmail())){
            throw new EmailAlreadyFoundException("A patient with this email already exists"+patientRequestDto.getEmail());
        }

        patient.setName(patientRequestDto.getName());
        patient.setAddress(patientRequestDto.getAddress());
        patient.setEmail(patientRequestDto.getEmail());
        patient.setDateOfBirth(LocalDate.parse(patientRequestDto.getDateOfBirth()));

        Patient updatedPatient = patientRepository.save(patient);
        return PatientMapper.toDto(updatedPatient);


    }


}
