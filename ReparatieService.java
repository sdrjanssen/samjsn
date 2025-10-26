package com.samjsn.samjsn.service;

import com.samjsn.samjsn.dto.ReparatieDto;
import com.samjsn.samjsn.dto.ReparatiehandelingDto;
import com.samjsn.samjsn.model.Auto;
import com.samjsn.samjsn.model.Reparatie;
import com.samjsn.samjsn.model.Reparatiehandeling;
import com.samjsn.samjsn.repository.AutoRepository;
import com.samjsn.samjsn.repository.ReparatieRepository;
import com.samjsn.samjsn.repository.ReparatiehandelingRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReparatieService {

    private final ReparatieRepository reparatieRepository;
    private final AutoRepository autoRepository;
    private final ReparatiehandelingRepository reparatiehandelingRepository;

    public ReparatieService(ReparatieRepository reparatieRepository, AutoRepository autoRepository,
                            ReparatiehandelingRepository reparatiehandelingRepository) {
        this.reparatieRepository = reparatieRepository;
        this.autoRepository = autoRepository;
        this.reparatiehandelingRepository = reparatiehandelingRepository;
    }

    public ReparatieDto createReparatie(ReparatieDto reparatieDto) {
        Auto auto = autoRepository.findById(reparatieDto.getAutoId())
                .orElseThrow(() -> new RuntimeException("Auto niet gevonden"));

        Reparatie reparatie = new Reparatie();
        reparatie.setAuto(auto);
        reparatie.setStartdatum(reparatieDto.getStartdatum());
        reparatie.setStatus(reparatieDto.getStatus());
        reparatie.setTotaalprijs(0.0);

        Reparatie saved = reparatieRepository.save(reparatie);
        return convertToDto(saved);
    }

    public ReparatiehandelingDto addHandeling(Long reparatieId, ReparatiehandelingDto dto) {
        Reparatie reparatie = reparatieRepository.findById(reparatieId)
                .orElseThrow(() -> new RuntimeException("Reparatie niet gevonden"));

        Reparatiehandeling handeling = new Reparatiehandeling();
        handeling.setNaam(dto.getNaam());
        handeling.setPrijs(dto.getPrijs());
        handeling.setReparatie(reparatie);

        Reparatiehandeling saved = reparatiehandelingRepository.save(handeling);

        reparatie.setTotaalprijs(reparatie.getTotaalprijs() + dto.getPrijs());
        reparatieRepository.save(reparatie);

        ReparatiehandelingDto resultDto = new ReparatiehandelingDto();
        resultDto.setId(saved.getId());
        resultDto.setNaam(saved.getNaam());
        resultDto.setPrijs(saved.getPrijs());
        resultDto.setReparatieId(saved.getReparatie().getId());
        return resultDto;
    }

    public ReparatieDto updateStatus(Long id, String status) {
        Reparatie reparatie = reparatieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reparatie niet gevonden"));

        reparatie.setStatus(status);
        Reparatie updated = reparatieRepository.save(reparatie);
        return convertToDto(updated);
    }

    public ReparatieDto getReparatieById(Long id) {
        Reparatie reparatie = reparatieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reparatie niet gevonden"));
        return convertToDto(reparatie);
    }

    public List<ReparatieDto> getReparatiesByAutoId(Long autoId) {
        return reparatieRepository.findByAutoId(autoId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    private ReparatieDto convertToDto(Reparatie reparatie) {
        ReparatieDto dto = new ReparatieDto();
        dto.setId(reparatie.getId());
        dto.setAutoId(reparatie.getAuto().getId());
        dto.setStartdatum(reparatie.getStartdatum());
        dto.setStatus(reparatie.getStatus());
        dto.setTotaalprijs(reparatie.getTotaalprijs());
        return dto;
    }
}