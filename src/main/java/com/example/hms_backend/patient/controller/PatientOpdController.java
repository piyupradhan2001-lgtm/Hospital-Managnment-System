package com.example.hms_backend.patient.controller;

import com.example.hms_backend.patient.dto.PatientOpdFormDto;
import com.example.hms_backend.patient.service.PatientOpdService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/patient/opd")
public class PatientOpdController {

    @Autowired
    private PatientOpdService patientOpdService;

    @PostMapping("/add")
    public ResponseEntity<?> createOpdVisit(@Valid @RequestBody PatientOpdFormDto formDto) {
        Long visitId = patientOpdService.createOpdVisit(formDto);
        return ResponseEntity.ok("OPD visit created with ID: " + visitId);
    }

    // GET ALL OPD VISITS
    @GetMapping("/get-all")
    public ResponseEntity<?> getAllOpdVisits() {
        return ResponseEntity.ok(patientOpdService.getAllOpdVisits());
    }
}
