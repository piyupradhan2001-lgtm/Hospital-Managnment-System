package com.example.hms_backend.patient.repo;

import com.example.hms_backend.patient.entity.PatientOpd;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientOpdRepo extends JpaRepository<PatientOpd, Long> {

    PatientOpd findTopByPatient_IdOrderByIdDesc(Long patientId);

    boolean existsByPatient_Id(Long patientId);
}
