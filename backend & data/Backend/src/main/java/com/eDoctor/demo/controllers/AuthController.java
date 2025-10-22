package com.eDoctor.demo.controllers;
import com.eDoctor.demo.config.PatientAuthenticationProvider;
import com.eDoctor.demo.dtos.CredentialsDto;
import com.eDoctor.demo.dtos.PatientDto;
import com.eDoctor.demo.entities.Patient;
import com.eDoctor.demo.services.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

@RestController
public class AuthController {
    @Autowired
    private PatientService patientService;
    @Autowired
    private PatientAuthenticationProvider patientAuthenticationProvider;

    @PostMapping("/login")
    public ResponseEntity<PatientDto> login(@RequestBody CredentialsDto credentialsDto){
        PatientDto patientDto = patientService.login(credentialsDto);
        patientDto.setToken(patientAuthenticationProvider.createToken(patientDto));
        return ResponseEntity.ok(patientDto);

    }
    @PostMapping("/register")
    public ResponseEntity<Patient> register(@RequestBody  Patient patient) {
        Patient createdPatient = patientService.register(patient);
        return ResponseEntity.created(URI.create("/users/" + createdPatient.getId())).body(createdPatient);
    }

}
