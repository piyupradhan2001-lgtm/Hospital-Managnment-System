package com.example.hms_backend.ambulance.service;

import com.example.hms_backend.ambulance.dto.AmbulanceAssignmentDTO;
import com.example.hms_backend.ambulance.entity.AmbulanceAssignment;
import com.example.hms_backend.ambulance.mapper.AmbulanceAssignmentMapper;
import com.example.hms_backend.ambulance.repo.AmbulanceAssignmentRepo;
import com.example.hms_backend.enums.AmbulanceEnums;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AmbulanceAssignmentServiceImpl implements AmbulanceAssignmentService {

    @Autowired
    AmbulanceAssignmentRepo repo;

    @Autowired
    AmbulanceAssignmentMapper mapper;

    @Override
    public void saveAmbulanceAssignment(AmbulanceAssignmentDTO dto) {
        AmbulanceAssignment entity = mapper.dtoToEntity(dto);
        repo.save(entity);
    }

    @Override
    public AmbulanceAssignmentDTO updateAmbulanceAssignment(AmbulanceAssignmentDTO dto) {

        AmbulanceAssignment exist = repo.findById(dto.getId())
                .orElseThrow(() -> new RuntimeException("Assignment Not Found"));

        // map new values
        AmbulanceAssignment updated = mapper.dtoToEntity(dto);
        updated.setId(exist.getId());

        repo.save(updated);

        return mapper.EntityToDTO(updated);
    }

    @Override
    public AmbulanceAssignmentDTO getAssignment(Long id) {
        AmbulanceAssignment aa = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Assignment Not Found"));
        return mapper.EntityToDTO(aa);
    }

    // Completed Assignments
    @Override
    public List<AmbulanceAssignmentDTO> findAllCompletedAmbulanceAssignments() {
        return repo.findAll().stream()
                .filter(a -> a.getStatus() == AmbulanceEnums.AssignmentStatus.COMPLETED)
                .map(mapper::EntityToDTO)
                .collect(Collectors.toList());
    }

    // In Progress + Scheduled
    @Override
    public List<AmbulanceAssignmentDTO> findAllInProgressAmbulanceAssignments() {
        return repo.findAll().stream()
                .filter(a -> a.getStatus() == AmbulanceEnums.AssignmentStatus.SCHEDULED
                        || a.getStatus() == AmbulanceEnums.AssignmentStatus.IN_PROGRESS)
                .map(mapper::EntityToDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    @Override
    public void updateAssignmentStatus(Long id, String status) {

        AmbulanceAssignment aa = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Assignment Not Found"));

        aa.setStatus(AmbulanceEnums.AssignmentStatus.valueOf(status));

        if (status.equals("IN_PROGRESS") || status.equals("SCHEDULED")) {
            aa.getAmbulance().setAmbulanceStatus(AmbulanceEnums.AmbulanceStatus.ON_DUTY);
        } else {
            aa.getAmbulance().setAmbulanceStatus(AmbulanceEnums.AmbulanceStatus.AVAILABLE);
        }
    }
}
