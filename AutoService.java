package com.samjsn.samjsn.service;

import com.samjsn.samjsn.dto.AutoDto;
import com.samjsn.samjsn.model.Auto;
import com.samjsn.samjsn.model.Klant;
import com.samjsn.samjsn.repository.AutoRepository;
import com.samjsn.samjsn.repository.KlantRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class AutoService {

    private final AutoRepository autoRepository;
    private final KlantRepository klantRepository;

    @Value("${upload.path}")
    private String uploadPath;

    public AutoService(AutoRepository autoRepository, KlantRepository klantRepository) {
        this.autoRepository = autoRepository;
        this.klantRepository = klantRepository;
    }

    public AutoDto createAuto(AutoDto autoDto) {
        Klant klant = klantRepository.findById(autoDto.getKlantId())
                .orElseThrow(() -> new RuntimeException("Klant niet gevonden met id: " + autoDto.getKlantId()));

        Auto auto = new Auto();
        auto.setKenteken(autoDto.getKenteken());
        auto.setMerk(autoDto.getMerk());
        auto.setModel(autoDto.getModel());
        auto.setBouwjaar(autoDto.getBouwjaar());
        auto.setKlant(klant);

        Auto savedAuto = autoRepository.save(auto);
        return convertToDto(savedAuto);
    }

    public List<AutoDto> getAllAutos() {
        return autoRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public AutoDto getAutoById(Long id) {
        Auto auto = autoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Auto niet gevonden met id: " + id));
        return convertToDto(auto);
    }

    public List<AutoDto> getAutosByKlantId(Long klantId) {
        return autoRepository.findByKlantId(klantId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public String uploadAutopapieren(Long autoId, MultipartFile file) throws IOException {
        Auto auto = autoRepository.findById(autoId)
                .orElseThrow(() -> new RuntimeException("Auto niet gevonden met id: " + autoId));

        if (file.isEmpty()) {
            throw new RuntimeException("Bestand is leeg");
        }

        Path uploadDir = Paths.get(uploadPath);
        if (!Files.exists(uploadDir)) {
            Files.createDirectories(uploadDir);
        }

        String originalFilename = file.getOriginalFilename();
        String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
        String uniqueFilename = UUID.randomUUID().toString() + extension;

        Path filePath = uploadDir.resolve(uniqueFilename);
        Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

        auto.setAutopapierenPad(uniqueFilename);
        autoRepository.save(auto);

        return uniqueFilename;
    }

    public byte[] downloadAutopapieren(Long autoId) throws IOException {
        Auto auto = autoRepository.findById(autoId)
                .orElseThrow(() -> new RuntimeException("Auto niet gevonden met id: " + autoId));

        if (auto.getAutopapierenPad() == null) {
            throw new RuntimeException("Geen autopapieren gevonden voor deze auto");
        }

        Path filePath = Paths.get(uploadPath).resolve(auto.getAutopapierenPad());

        if (!Files.exists(filePath)) {
            throw new RuntimeException("Bestand niet gevonden op server");
        }

        return Files.readAllBytes(filePath);
    }

    private AutoDto convertToDto(Auto auto) {
        return new AutoDto(
                auto.getId(),
                auto.getKenteken(),
                auto.getMerk(),
                auto.getModel(),
                auto.getBouwjaar(),
                auto.getKlant().getId(),
                auto.getAutopapierenPad()
        );
    }
}