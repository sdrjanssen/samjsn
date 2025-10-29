package com.samjsn.samjsn.controller;

import com.samjsn.samjsn.dto.KlantDto;
import com.samjsn.samjsn.service.KlantService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/klanten")
public class KlantController {

    private final KlantService klantService;

    public KlantController(KlantService klantService) {
        this.klantService = klantService;
    }

    @PostMapping
    @PreAuthorize("hasRole('KASSAMEDEWERKER')")
    public ResponseEntity<KlantDto> createKlant(@Valid @RequestBody KlantDto klantDto) {
        KlantDto createdKlant = klantService.createKlant(klantDto);
        return new ResponseEntity<>(createdKlant, HttpStatus.CREATED);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('KASSAMEDEWERKER', 'MONTEUR')")
    public ResponseEntity<List<KlantDto>> getAllKlanten() {
        List<KlantDto> klanten = klantService.getAllKlanten();
        return ResponseEntity.ok(klanten);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('KASSAMEDEWERKER', 'MONTEUR')")
    public ResponseEntity<KlantDto> getKlantById(@PathVariable Long id) {
        KlantDto klant = klantService.getKlantById(id);
        return ResponseEntity.ok(klant);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('KASSAMEDEWERKER')")
    public ResponseEntity<KlantDto> updateKlant(@PathVariable Long id, @Valid @RequestBody KlantDto klantDto) {
        KlantDto updatedKlant = klantService.updateKlant(id, klantDto);
        return ResponseEntity.ok(updatedKlant);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('KASSAMEDEWERKER')")
    public ResponseEntity<String> deleteKlant(@PathVariable Long id) {
        klantService.deleteKlant(id);
        return ResponseEntity.ok("Klant succesvol verwijderd");
    }
}