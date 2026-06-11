package com.example.patientservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class PatientRequestDto {
    @NotBlank(message = "name is required")
    @Size(max = 100,message = "name should not exists 100 characters")
    private String name;
    @NotBlank(message = "address is required")
    private String address;
    @NotBlank(message = "email is required")
    @Email(message = "email should be valid")
    private String email;
    @NotBlank(message ="dateOfBirth is required" )
    private String dateOfBirth;
    @NotBlank(message ="registeredDate is required" )
    private String registeredDate;

}
