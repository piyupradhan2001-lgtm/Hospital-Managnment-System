package com.example.hms_backend.patient.mapper;

import com.example.hms_backend.department.entity.Department;
import com.example.hms_backend.doctor.entity.Doctor;
import com.example.hms_backend.patient.dto.PatientOpdDto;
import com.example.hms_backend.patient.entity.Patient;
import com.example.hms_backend.patient.entity.PatientOpd;
import org.springframework.stereotype.Component;

@Component
public class PatientOpdMapper {

    // =========================
    // DTO → ENTITY
    // =========================
    public PatientOpd toEntity(
            PatientOpdDto dto,
            Patient patient,
            Department dept,
            Doctor doctor,
            PatientOpd parentVisit,
            Department referredDept,
            Doctor referredDoc) {

        if (dto == null) return null;

        PatientOpd opd = new PatientOpd();
        opd.setPatient(patient);
        opd.setDepartment(dept);
        opd.setDoctor(doctor);
        opd.setParentVisit(parentVisit);
        opd.setVisitDate(dto.getVisitDate());
        opd.setVisitSequenceType(dto.getVisitSequenceType());
        opd.setStatus(dto.getStatus());
        opd.setReferredToDepartment(referredDept);
        opd.setReferredToDoctor(referredDoc);
        opd.setReason(dto.getReason());
        opd.setSymptoms(dto.getSymptoms());

        return opd;
    }

    // =========================
    // ENTITY → DTO
    // =========================
    public PatientOpdDto toDto(PatientOpd opd) {

        if (opd == null) return null;

        PatientOpdDto dto = new PatientOpdDto();

        dto.setId(opd.getId());

        // Safe patient id
        if (opd.getPatient() != null) {
            dto.setPatientId(opd.getPatient().getId());
        }

        // Safe department id
        if (opd.getDepartment() != null) {
            dto.setDepartmentId(opd.getDepartment().getId());
        }

        // Safe doctor id
        if (opd.getDoctor() != null) {
            dto.setDoctorId(opd.getDoctor().getId());
        }

        // Parent visit
        dto.setParentVisitId(
                opd.getParentVisit() != null ? opd.getParentVisit().getId() : null
        );

        dto.setVisitDate(opd.getVisitDate());
        dto.setVisitSequenceType(opd.getVisitSequenceType());
        dto.setStatus(opd.getStatus());

        // Referral department
        dto.setReferredToDepartmentId(
                opd.getReferredToDepartment() != null
                        ? opd.getReferredToDepartment().getId()
                        : null
        );

        // Referral doctor
        dto.setReferredToDoctorId(
                opd.getReferredToDoctor() != null
                        ? opd.getReferredToDoctor().getId()
                        : null
        );

        dto.setReason(opd.getReason());
        dto.setSymptoms(opd.getSymptoms());

        return dto;
    }
}
