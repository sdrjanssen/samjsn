package com.samjsn.samjsn.service;

import com.samjsn.samjsn.dto.KlantDto;
import com.samjsn.samjsn.model.Klant;
import com.samjsn.samjsn.repository.KlantRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class KlantService {

    private final KlantRepository klantRepository;

    public KlantService(KlantRepository klantRepository) {
        this.klantRepository = klantRepository;
    }

    public KlantDto createKlant(KlantDto klantDto) {
        Klant klant = new Klant();
        klant.setNaam(klantDto.getNaam());
        klant.setTelefoonnummer(klantDto.getTelefoonnummer());
        klant.setEmail(klantDto.getEmail());

        Klant savedKlant = klantRepository.save(klant);
        return convertToDto(savedKlant);
    }

    public List<KlantDto> getAllKlanten() {
        return klantRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public KlantDto getKlantById(Long id) {
        Klant klant = klantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Klant niet gevonden met id: " + id));
        return convertToDto(klant);
    }

    public KlantDto updateKlant(Long id, KlantDto klantDto) {
        Klant klant = klantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Klant niet gevonden met id: " + id));

        klant.setNaam(klantDto.getNaam());
        klant.setTelefoonnummer(klantDto.getTelefoonnummer());
        klant.setEmail(klantDto.getEmail());

        Klant updatedKlant = klantRepository.save(klant);
        return convertToDto(updatedKlant);
    }

    public void deleteKlant(Long id) {
        if (!klantRepository.existsById(id)) {
            throw new RuntimeException("Klant niet gevonden met id: " + id);
        }
        klantRepository.deleteById(id);
    }

    private KlantDto convertToDto(Klant klant) {
        return new KlantDto(
                klant.getId(),
                klant.getNaam(),
                klant.getTelefoonnummer(),
                klant.getEmail()
        );
    }
}