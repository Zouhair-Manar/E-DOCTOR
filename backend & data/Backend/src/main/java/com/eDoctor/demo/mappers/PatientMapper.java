package com.eDoctor.demo.mappers;

import com.eDoctor.demo.dtos.PatientDto;
import com.eDoctor.demo.entities.Patient;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PatientMapper {
    @Mapping(source = "id", target = "id")
    @Mapping(source = "prenom", target = "prenom")
    @Mapping(source = "nom", target = "nom")
    @Mapping(source = "email", target = "email")
    @Mapping(source = "role", target = "role")
    @Mapping(source = "age", target = "age")
    @Mapping(source = "region", target = "region")
    PatientDto toPatientDto(Patient patient);
}
