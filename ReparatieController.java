package com.samjsn.samjsn.controller;

import com.samjsn.samjsn.dto.ReparatieDto;
import com.samjsn.samjsn.dto.ReparatiehandelingDto;
import com.samjsn.samjsn.service.ReparatieService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/reparaties")
public class ReparatieController {

    private final ReparatieService reparatieService;

    public ReparatieController(ReparatieService reparatieService) {
        this.reparatieService = reparatieService;
    }

    @PostMapping
    @PreAuthorize("hasRole('MONTEUR')")
    public ResponseEntity<ReparatieDto> createReparatie(@Valid @RequestBody ReparatieDto reparatieDto) {
        ReparatieDto created = reparatieService.createReparatie(reparatieDto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @PostMapping("/{reparatieId}/handelingen")
    @PreAuthorize("hasRole('MONTEUR')")
    public ResponseEntity<ReparatiehandelingDto> addHandeling(@PathVariable Long reparatieId,
                                                              @Valid @RequestBody ReparatiehandelingDto dto) {
        ReparatiehandelingDto created = reparatieService.addHandeling(reparatieId, dto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @PutMapping("/{id}/status")
    @PreAuthorize("hasRole('MONTEUR')")
    public ResponseEntity<ReparatieDto> updateStatus(@PathVariable Long id,
                                                     @RequestBody Map<String, String> request) {
        String status = request.get("status");
        ReparatieDto updated = reparatieService.updateStatus(id, status);
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('KASSAMEDEWERKER', 'MONTEUR')")
    public ResponseEntity<ReparatieDto> getReparatieById(@PathVariable Long id) {
        ReparatieDto reparatie = reparatieService.getReparatieById(id);
        return ResponseEntity.ok(reparatie);
    }

    @GetMapping("/auto/{autoId}")
    @PreAuthorize("hasAnyRole('KASSAMEDEWERKER', 'MONTEUR')")
    public ResponseEntity<List<ReparatieDto>> getReparatiesByAuto(@PathVariable Long autoId) {
        List<ReparatieDto> reparaties = reparatieService.getReparatiesByAutoId(autoId);
        return ResponseEntity.ok(reparaties);
    }
}