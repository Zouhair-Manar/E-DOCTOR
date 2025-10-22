package com.eDoctor.demo.entities;

import lombok.Data;

import java.util.List;

@Data
public class Symptom {
    private String patientId;
    private String symptoms;
    private String region;
    private int age;
    private String maladie;


}
