package com.example.hms_backend.patient.service;

import com.example.hms_backend.patient.dto.PatientOpdFormDto;
import com.example.hms_backend.patient.dto.PatientOpdResponseDto;

import java.util.List;

public interface PatientOpdService {

    Long createOpdVisit(PatientOpdFormDto formDto);

    List<PatientOpdResponseDto> getAllOpdVisits();
}
