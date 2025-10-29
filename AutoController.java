package com.samjsn.samjsn.controller;

import com.samjsn.samjsn.dto.AutoDto;
import com.samjsn.samjsn.service.AutoService;
import jakarta.validation.Valid;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/autos")
public class AutoController {

    private final AutoService autoService;

    public AutoController(AutoService autoService) {
        this.autoService = autoService;
    }

    @PostMapping
    @PreAuthorize("hasRole('KASSAMEDEWERKER')")
    public ResponseEntity<AutoDto> createAuto(@Valid @RequestBody AutoDto autoDto) {
        AutoDto createdAuto = autoService.createAuto(autoDto);
        return new ResponseEntity<>(createdAuto, HttpStatus.CREATED);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('KASSAMEDEWERKER', 'MONTEUR')")
    public ResponseEntity<List<AutoDto>> getAllAutos() {
        List<AutoDto> autos = autoService.getAllAutos();
        return ResponseEntity.ok(autos);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('KASSAMEDEWERKER', 'MONTEUR')")
    public ResponseEntity<AutoDto> getAutoById(@PathVariable Long id) {
        AutoDto auto = autoService.getAutoById(id);
        return ResponseEntity.ok(auto);
    }

    @GetMapping("/klant/{klantId}")
    @PreAuthorize("hasAnyRole('KASSAMEDEWERKER', 'MONTEUR')")
    public ResponseEntity<List<AutoDto>> getAutosByKlantId(@PathVariable Long klantId) {
        List<AutoDto> autos = autoService.getAutosByKlantId(klantId);
        return ResponseEntity.ok(autos);
    }

    @PostMapping("/{id}/upload")
    @PreAuthorize("hasRole('KASSAMEDEWERKER')")
    public ResponseEntity<String> uploadAutopapieren(@PathVariable Long id, @RequestParam("file") MultipartFile file) {
        try {
            String filename = autoService.uploadAutopapieren(id, file);
            return ResponseEntity.ok("Autopapieren succesvol geupload: " + filename);
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Fout bij uploaden: " + e.getMessage());
        }
    }

    @GetMapping("/{id}/download")
    @PreAuthorize("hasAnyRole('KASSAMEDEWERKER', 'MONTEUR')")
    public ResponseEntity<Resource> downloadAutopapieren(@PathVariable Long id) {
        try {
            byte[] data = autoService.downloadAutopapieren(id);
            ByteArrayResource resource = new ByteArrayResource(data);

            return ResponseEntity.ok()
                    .contentType(MediaType.APPLICATION_PDF)
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"autopapieren.pdf\"")
                    .body(resource);
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
}