package com.samjsn.samjsn.dto;

import jakarta.validation.constraints.NotNull;

public class ReparatiehandelingDto {

    private Long id;

    @NotNull(message = "Naam is verplicht")
    private String naam;

    @NotNull(message = "Prijs is verplicht")
    private Double prijs;

    @NotNull(message = "Reparatie ID is verplicht")
    private Long reparatieId;

    public ReparatiehandelingDto() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNaam() {
        return naam;
    }

    public void setNaam(String naam) {
        this.naam = naam;
    }

    public Double getPrijs() {
        return prijs;
    }

    public void setPrijs(Double prijs) {
        this.prijs = prijs;
    }

    public Long getReparatieId() {
        return reparatieId;
    }

    public void setReparatieId(Long reparatieId) {
        this.reparatieId = reparatieId;
    }
}