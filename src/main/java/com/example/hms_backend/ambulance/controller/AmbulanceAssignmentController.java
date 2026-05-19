package com.example.hms_backend.ambulance.controller;

import com.example.hms_backend.ambulance.dto.AmbulanceAssignmentDTO;
import com.example.hms_backend.ambulance.service.AmbulanceAssignmentService;
import com.example.hms_backend.ambulance.service.AmbulanceService;
import com.example.hms_backend.ambulance.service.DriverService;
import com.example.hms_backend.enums.AmbulanceEnums;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/ambulance/assignment")
@CrossOrigin(origins = "*")
public class AmbulanceAssignmentController {

    @Autowired
    private AmbulanceAssignmentService ambulanceAssignmentService;

    @Autowired
    private AmbulanceService ambulanceService;

    @Autowired
    private DriverService driverService;

    // ==================
    //  GET DROPDOWN DATA
    // ==================
    @GetMapping("/form-data")
    public ResponseEntity<Map<String, Object>> getFormData() {
        Map<String, Object> data = new HashMap<>();
        data.put("driverList", driverService.findAllDriver());
        data.put("ambulanceList", ambulanceService.findAllAmbulance());
        data.put("assignmentStatus", AmbulanceEnums.AssignmentStatus.values());
        return ResponseEntity.ok(data);
    }

    // ===============================
    // CREATE NEW AMBULANCE ASSIGNMENT
    // ===============================
    @PostMapping("/add")
    public ResponseEntity<?> addAmbulanceAssignment(@Valid @RequestBody AmbulanceAssignmentDTO dto) {

        try {
            ambulanceAssignmentService.saveAmbulanceAssignment(dto);
            return ResponseEntity.ok(Map.of("message", "Ambulance Trip Assigned Successfully!"));
        } catch (DataIntegrityViolationException e) {
            return ResponseEntity.badRequest().body(
                    Map.of("error", "Invalid data, duplicate entry or constraint violation")
            );
        }
    }

    // =======================
    // UPDATE ASSIGNMENT (PUT)
    // =======================
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateAmbulanceAssignment(
            @PathVariable Long id,
            @Valid @RequestBody AmbulanceAssignmentDTO dto
    ) {

        dto.setId(id); // force update ID

        try {
            AmbulanceAssignmentDTO updated = ambulanceAssignmentService.updateAmbulanceAssignment(dto);
            return ResponseEntity.ok(Map.of(
                    "message", "Assignment Updated Successfully!",
                    "data", updated
            ));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    // ===============================
    // CHANGE ASSIGNMENT STATUS ONLY
    // ===============================
    @PutMapping("/status/{id}")
    public ResponseEntity<?> changeAssignmentStatus(@PathVariable Long id,
                                                    @RequestParam String status) {

        ambulanceAssignmentService.updateAssignmentStatus(id, status);
        return ResponseEntity.ok(Map.of("message", "Assignment Status Updated Successfully!"));
    }

    // ======================
    //  GET SINGLE ASSIGNMENT
    // ======================
    @GetMapping("/{id}")
    public ResponseEntity<?> getOne(@PathVariable Long id) {
        AmbulanceAssignmentDTO dto = ambulanceAssignmentService.getAssignment(id);
        return ResponseEntity.ok(dto);
    }

    // ==============================================
    //  GET ALL ASSIGNMENTS (IN PROGRESS + COMPLETED)
    // ==============================================
    @GetMapping("/view")
    public ResponseEntity<Map<String, Object>> viewAssignments() {

        Map<String, Object> data = new HashMap<>();
        data.put("ambulances", ambulanceService.findAllAmbulanceFullObject());
        data.put("drivers", driverService.findAllDriverFullObject());
        data.put("assignments", ambulanceAssignmentService.findAllInProgressAmbulanceAssignments());
        data.put("completedAssignments", ambulanceAssignmentService.findAllCompletedAmbulanceAssignments());

        return ResponseEntity.ok(data);
    }
}
