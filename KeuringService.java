package com.samjsn.samjsn.service;

import com.samjsn.samjsn.dto.KeuringDto;
import com.samjsn.samjsn.dto.TekortkomingDto;
import com.samjsn.samjsn.model.Auto;
import com.samjsn.samjsn.model.Keuring;
import com.samjsn.samjsn.model.Tekortkoming;
import com.samjsn.samjsn.repository.AutoRepository;
import com.samjsn.samjsn.repository.KeuringRepository;
import com.samjsn.samjsn.repository.TekortkomingRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class KeuringService {

    private final KeuringRepository keuringRepository;
    private final AutoRepository autoRepository;
    private final TekortkomingRepository tekortkomingRepository;

    public KeuringService(KeuringRepository keuringRepository, AutoRepository autoRepository,
                          TekortkomingRepository tekortkomingRepository) {
        this.keuringRepository = keuringRepository;
        this.autoRepository = autoRepository;
        this.tekortkomingRepository = tekortkomingRepository;
    }

    public KeuringDto createKeuring(KeuringDto keuringDto) {
        Auto auto = autoRepository.findById(keuringDto.getAutoId())
                .orElseThrow(() -> new RuntimeException("Auto niet gevonden met id: " + keuringDto.getAutoId()));

        Keuring keuring = new Keuring();
        keuring.setAuto(auto);
        keuring.setKeuringsdatum(keuringDto.getKeuringsdatum());
        keuring.setGoedgekeurd(false);
        keuring.setPrijs(45.0);

        Keuring savedKeuring = keuringRepository.save(keuring);
        return convertToDto(savedKeuring);
    }

    public TekortkomingDto addTekortkoming(Long keuringId, TekortkomingDto tekortkomingDto) {
        Keuring keuring = keuringRepository.findById(keuringId)
                .orElseThrow(() -> new RuntimeException("Keuring niet gevonden"));

        Tekortkoming tekortkoming = new Tekortkoming();
        tekortkoming.setKeuring(keuring);
        tekortkoming.setBeschrijving(tekortkomingDto.getBeschrijving());
        tekortkoming.setGeschatteKosten(tekortkomingDto.getGeschatteKosten());

        Tekortkoming saved = tekortkomingRepository.save(tekortkoming);

        TekortkomingDto dto = new TekortkomingDto();
        dto.setId(saved.getId());
        dto.setKeuringId(saved.getKeuring().getId());
        dto.setBeschrijving(saved.getBeschrijving());
        dto.setGeschatteKosten(saved.getGeschatteKosten());
        return dto;
    }

    public KeuringDto updateKeuringStatus(Long id, Boolean goedgekeurd) {
        Keuring keuring = keuringRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Keuring niet gevonden"));

        keuring.setGoedgekeurd(goedgekeurd);
        Keuring updated = keuringRepository.save(keuring);
        return convertToDto(updated);
    }

    public List<KeuringDto> getKeuringenByAutoId(Long autoId) {
        return keuringRepository.findByAutoId(autoId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    private KeuringDto convertToDto(Keuring keuring) {
        return new KeuringDto(
                keuring.getId(),
                keuring.getAuto().getId(),
                keuring.getKeuringsdatum(),
                keuring.getGoedgekeurd(),
                keuring.getPrijs()
        );
    }
}