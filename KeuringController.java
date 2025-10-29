package com.samjsn.samjsn.controller;

import com.samjsn.samjsn.dto.KeuringDto;
import com.samjsn.samjsn.dto.TekortkomingDto;
import com.samjsn.samjsn.service.KeuringService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/keuringen")
public class KeuringController {

    private final KeuringService keuringService;

    public KeuringController(KeuringService keuringService) {
        this.keuringService = keuringService;
    }

    @PostMapping
    @PreAuthorize("hasRole('MONTEUR')")
    public ResponseEntity<KeuringDto> createKeuring(@Valid @RequestBody KeuringDto keuringDto) {
        KeuringDto created = keuringService.createKeuring(keuringDto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @PostMapping("/{keuringId}/tekortkomingen")
    @PreAuthorize("hasRole('MONTEUR')")
    public ResponseEntity<TekortkomingDto> addTekortkoming(@PathVariable Long keuringId,
                                                           @Valid @RequestBody TekortkomingDto dto) {
        TekortkomingDto created = keuringService.addTekortkoming(keuringId, dto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @PutMapping("/{id}/status")
    @PreAuthorize("hasRole('MONTEUR')")
    public ResponseEntity<KeuringDto> updateStatus(@PathVariable Long id,
                                                   @RequestBody Map<String, Boolean> request) {
        Boolean goedgekeurd = request.get("goedgekeurd");
        KeuringDto updated = keuringService.updateKeuringStatus(id, goedgekeurd);
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/auto/{autoId}")
    @PreAuthorize("hasAnyRole('KASSAMEDEWERKER', 'MONTEUR')")
    public ResponseEntity<List<KeuringDto>> getKeuringenByAuto(@PathVariable Long autoId) {
        List<KeuringDto> keuringen = keuringService.getKeuringenByAutoId(autoId);
        return ResponseEntity.ok(keuringen);
    }
}