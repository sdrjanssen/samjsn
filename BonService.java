package com.samjsn.samjsn.service;

import com.samjsn.samjsn.dto.BonDto;
import com.samjsn.samjsn.dto.BonItemDto;
import com.samjsn.samjsn.model.Reparatie;
import com.samjsn.samjsn.model.Reparatiehandeling;
import com.samjsn.samjsn.repository.ReparatieRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class BonService {

    private final ReparatieRepository reparatieRepository;
    private static final Double BTW_PERCENTAGE = 0.21;

    public BonService(ReparatieRepository reparatieRepository) {
        this.reparatieRepository = reparatieRepository;
    }

    public BonDto genereerBon(Long reparatieId) {
        Reparatie reparatie = reparatieRepository.findById(reparatieId)
                .orElseThrow(() -> new RuntimeException("Reparatie niet gevonden"));

        BonDto bon = new BonDto();
        bon.setReparatieId(reparatie.getId());
        bon.setKenteken(reparatie.getAuto().getKenteken());
        bon.setKlantNaam(reparatie.getAuto().getKlant().getNaam());
        bon.setDatum(LocalDate.now());

        Double keuringKosten = 45.0;
        Double keuringBtw = keuringKosten * BTW_PERCENTAGE;
        Double keuringTotaal = keuringKosten + keuringBtw;

        bon.setKeuringKosten(keuringKosten);
        bon.setKeuringBtw(keuringBtw);
        bon.setKeuringTotaal(keuringTotaal);

        List<BonItemDto> items = new ArrayList<>();
        Double subtotaal = keuringKosten;
        Double btwTotaal = keuringBtw;

        for (Reparatiehandeling handeling : reparatie.getReparatiehandelingen()) {
            Double prijs = handeling.getPrijs();
            Double btw = prijs * BTW_PERCENTAGE;
            Double totaal = prijs + btw;

            items.add(new BonItemDto(handeling.getNaam(), prijs, btw, totaal));

            subtotaal += prijs;
            btwTotaal += btw;
        }

        bon.setReparatiehandelingen(items);
        bon.setSubtotaal(subtotaal);
        bon.setBtwTotaal(btwTotaal);
        bon.setTotaalBedrag(subtotaal + btwTotaal);

        return bon;
    }

    public void markeerAlsBetaald(Long reparatieId) {
        Reparatie reparatie = reparatieRepository.findById(reparatieId)
                .orElseThrow(() -> new RuntimeException("Reparatie niet gevonden"));

        reparatie.setStatus("BETAALD");
        reparatieRepository.save(reparatie);
    }
}