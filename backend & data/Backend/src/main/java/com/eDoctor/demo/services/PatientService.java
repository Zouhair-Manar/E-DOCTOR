package com.eDoctor.demo.services;

import com.eDoctor.demo.dtos.CredentialsDto;
import com.eDoctor.demo.dtos.PatientDto;
import com.eDoctor.demo.entities.Patient;
import com.eDoctor.demo.exceptions.AppException;
import com.eDoctor.demo.mappers.PatientMapper;
import com.eDoctor.demo.repositories.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.nio.CharBuffer;
import java.util.Optional;


@Service
public class PatientService {
    @Autowired
    private  PatientRepository patientRepository;
    @Autowired
    private  PasswordEncoder passwordEncoder;
    @Autowired
    private PatientMapper patientMapper;

    public PatientDto login(CredentialsDto credentialsDto) {
        Patient patient = patientRepository.findByEmail(credentialsDto.email())
                .orElseThrow(() -> new AppException("Unknown user", HttpStatus.NOT_FOUND));
        if (passwordEncoder.matches(CharBuffer.wrap(credentialsDto.password()), patient.getPassword())) {
            PatientDto dto=patientMapper.toPatientDto(patient);
            System.out.println("DTO mappé : " + dto);
            System.out.println("patient : " + patient);


            return dto;

        }
        throw new AppException("Invalid password", HttpStatus.BAD_REQUEST);
    }

    public Patient register(Patient patient) {
        Optional<Patient> optionalPatient = patientRepository.findByEmail(patient.getEmail());

        if (optionalPatient.isPresent()) {
            throw new AppException("Login already exists", HttpStatus.BAD_REQUEST);
        }
        patient.setPassword(passwordEncoder.encode(CharBuffer.wrap(patient.getPassword())));
        patient.setRole("ROLE_USER");
        return patientRepository.save(patient);

    }



}
