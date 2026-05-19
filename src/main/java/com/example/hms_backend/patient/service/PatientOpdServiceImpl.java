package com.example.hms_backend.patient.service;

import com.example.hms_backend.patient.dto.PatientOpdFormDto;
import com.example.hms_backend.patient.dto.PatientOpdResponseDto;
import com.example.hms_backend.patient.entity.PatientOpd;
import com.example.hms_backend.patient.mapper.PatientMapper;
import com.example.hms_backend.patient.mapper.PatientOpdMapper;
import com.example.hms_backend.patient.repo.PatientOpdRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientOpdServiceImpl implements PatientOpdService {

    @Autowired
    private PatientOpdRepo patientOpdRepo;

    @Autowired
    private PatientMapper patientMapper;

    @Autowired
    private PatientOpdMapper patientOpdMapper;

    //  REQUIRED METHOD (ERROR FIX)
    @Override
    public Long createOpdVisit(PatientOpdFormDto formDto) {

        PatientOpd opd = new PatientOpd();
        opd.setVisitDate(formDto.getOpd().getVisitDate());
        opd.setStatus(formDto.getOpd().getStatus());
        opd.setVisitSequenceType(formDto.getOpd().getVisitSequenceType());
        opd.setReason(formDto.getOpd().getReason());
        opd.setSymptoms(formDto.getOpd().getSymptoms());

        PatientOpd saved = patientOpdRepo.save(opd);
        return saved.getId();
    }

    // GET ALL
    @Override
    public List<PatientOpdResponseDto> getAllOpdVisits() {

        List<PatientOpd> opdList = patientOpdRepo.findAll();

        return opdList.stream().map(opd -> {

            PatientOpdResponseDto responseDto = new PatientOpdResponseDto();

            responseDto.setPatient(
                    patientMapper.toDTO(opd.getPatient())
            );

            responseDto.setOpd(
                    patientOpdMapper.toDto(opd)
            );

            return responseDto;

        }).toList();
    }
}
