package com.example.hms_backend.ambulance.service;

import com.example.hms_backend.ambulance.dto.AmbulanceDTO;
import com.example.hms_backend.ambulance.entity.Ambulance;
import com.example.hms_backend.ambulance.mapper.AmbulanceMapper;
import com.example.hms_backend.ambulance.repo.AmbulanceRepo;
import com.example.hms_backend.enums.AmbulanceEnums;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AmbulanceServiceImpl implements AmbulanceService {

    @Autowired
    AmbulanceRepo ambulanceRepo;
    @Autowired
    AmbulanceMapper ambulanceMapper;

    @Override
    public void saveAmbulance(AmbulanceDTO ambulanceDTO)
    {
        Ambulance ambulance = ambulanceMapper.createDtoToAmbulance(ambulanceDTO);
        ambulanceRepo.save(ambulance);
    }

    // sending only id and name of ambulance
    @Override
    public List<AmbulanceDTO> findAllAmbulance() {
        return ambulanceRepo.findAll().stream()
                .map(a->
                {
                    AmbulanceDTO ambulanceDTO = new AmbulanceDTO();
                    ambulanceDTO.setAmbulanceId(a.getId());
                    ambulanceDTO.setVehicleNumber(a.getVehicleNumber());
                    return ambulanceDTO;
                }).toList();
    }

    @Override
    public Ambulance findAmbulanceById(Long id) {
        return ambulanceRepo.findById(id).orElseThrow(()->new RuntimeException("ambulance not found"));
    }

    //sending full data of ambulance
    @Override
    public List<AmbulanceDTO> findAllAmbulanceFullObject() {
        return ambulanceRepo.findAll().stream().
                map(a->
                {
                    AmbulanceDTO ambulanceDTO = new AmbulanceDTO();
                    ambulanceDTO = ambulanceMapper.ambulanceToCreateAmbulanceDTO(a);
                    return ambulanceDTO;
                }).collect(Collectors.toList());
    }
    @Override
    public void updateAmbulance(Long id, AmbulanceDTO dto) {

        Ambulance existing = ambulanceRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Ambulance not found"));

        // Update only passed fields
        existing.setVehicleNumber(dto.getVehicleNumber());
        existing.setAmbulanceType(AmbulanceEnums.AmbulanceType.valueOf(dto.getAmbulanceType()));
        existing.setAmbulanceStatus(AmbulanceEnums.AmbulanceStatus.valueOf(dto.getAmbulanceStatus()));
        existing.setLastMaintenanceDate(dto.getLastMaintenanceDate());

        ambulanceRepo.save(existing);
    }

    @Override
    public void deleteAmbulance(Long id) {

        Ambulance existing = ambulanceRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Ambulance not found"));

        ambulanceRepo.delete(existing);
    }

}

