package com.samjsn.samjsn.dto;

import jakarta.validation.constraints.NotNull;

public class TekortkomingDto {

    private Long id;

    @NotNull(message = "Keuring ID is verplicht")
    private Long keuringId;

    @NotNull(message = "Beschrijving is verplicht")
    private String beschrijving;

    private Double geschatteKosten;

    public TekortkomingDto() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getKeuringId() {
        return keuringId;
    }

    public void setKeuringId(Long keuringId) {
        this.keuringId = keuringId;
    }

    public String getBeschrijving() {
        return beschrijving;
    }

    public void setBeschrijving(String beschrijving) {
        this.beschrijving = beschrijving;
    }

    public Double getGeschatteKosten() {
        return geschatteKosten;
    }

    public void setGeschatteKosten(Double geschatteKosten) {
        this.geschatteKosten = geschatteKosten;
    }
}