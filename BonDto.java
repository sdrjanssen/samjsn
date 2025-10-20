package com.samjsn.samjsn.dto;

import java.time.LocalDate;
import java.util.List;

public class BonDto {

    private Long reparatieId;
    private String kenteken;
    private String klantNaam;
    private Double keuringKosten;
    private Double keuringBtw;
    private Double keuringTotaal;
    private List<BonItemDto> reparatiehandelingen;
    private Double subtotaal;
    private Double btwTotaal;
    private Double totaalBedrag;
    private LocalDate datum;

    public BonDto() {
    }

    public Long getReparatieId() {
        return reparatieId;
    }

    public void setReparatieId(Long reparatieId) {
        this.reparatieId = reparatieId;
    }

    public String getKenteken() {
        return kenteken;
    }

    public void setKenteken(String kenteken) {
        this.kenteken = kenteken;
    }

    public String getKlantNaam() {
        return klantNaam;
    }

    public void setKlantNaam(String klantNaam) {
        this.klantNaam = klantNaam;
    }

    public Double getKeuringKosten() {
        return keuringKosten;
    }

    public void setKeuringKosten(Double keuringKosten) {
        this.keuringKosten = keuringKosten;
    }

    public Double getKeuringBtw() {
        return keuringBtw;
    }

    public void setKeuringBtw(Double keuringBtw) {
        this.keuringBtw = keuringBtw;
    }

    public Double getKeuringTotaal() {
        return keuringTotaal;
    }

    public void setKeuringTotaal(Double keuringTotaal) {
        this.keuringTotaal = keuringTotaal;
    }

    public List<BonItemDto> getReparatiehandelingen() {
        return reparatiehandelingen;
    }

    public void setReparatiehandelingen(List<BonItemDto> reparatiehandelingen) {
        this.reparatiehandelingen = reparatiehandelingen;
    }

    public Double getSubtotaal() {
        return subtotaal;
    }

    public void setSubtotaal(Double subtotaal) {
        this.subtotaal = subtotaal;
    }

    public Double getBtwTotaal() {
        return btwTotaal;
    }

    public void setBtwTotaal(Double btwTotaal) {
        this.btwTotaal = btwTotaal;
    }

    public Double getTotaalBedrag() {
        return totaalBedrag;
    }

    public void setTotaalBedrag(Double totaalBedrag) {
        this.totaalBedrag = totaalBedrag;
    }

    public LocalDate getDatum() {
        return datum;
    }

    public void setDatum(LocalDate datum) {
        this.datum = datum;
    }
}