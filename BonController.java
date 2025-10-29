package com.samjsn.samjsn.controller;

import com.samjsn.samjsn.dto.BonDto;
import com.samjsn.samjsn.service.BonService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bonnen")
public class BonController {

    private final BonService bonService;

    public BonController(BonService bonService) {
        this.bonService = bonService;
    }

    @GetMapping("/reparatie/{reparatieId}")
    @PreAuthorize("hasRole('KASSAMEDEWERKER')")
    public ResponseEntity<BonDto> genereerBon(@PathVariable Long reparatieId) {
        BonDto bon = bonService.genereerBon(reparatieId);
        return ResponseEntity.ok(bon);
    }

    @PutMapping("/reparatie/{reparatieId}/betaald")
    @PreAuthorize("hasRole('KASSAMEDEWERKER')")
    public ResponseEntity<String> markeerAlsBetaald(@PathVariable Long reparatieId) {
        bonService.markeerAlsBetaald(reparatieId);
        return ResponseEntity.ok("Reparatie gemarkeerd als betaald");
    }
}