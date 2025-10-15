package com.samjsn.samjsn.dto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public class KeuringDto {

    private Long id;

    @NotNull(message = "Auto ID is verplicht")
    private Long autoId;

    @NotNull(message = "Keuringsdatum is verplicht")
    private LocalDate keuringsdatum;

    private Boolean goedgekeurd;
    private Double prijs;

    public KeuringDto() {
    }

    public KeuringDto(Long id, Long autoId, LocalDate keuringsdatum, Boolean goedgekeurd, Double prijs) {
        this.id = id;
        this.autoId = autoId;
        this.keuringsdatum = keuringsdatum;
        this.goedgekeurd = goedgekeurd;
        this.prijs = prijs;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getAutoId() {
        return autoId;
    }

    public void setAutoId(Long autoId) {
        this.autoId = autoId;
    }

    public LocalDate getKeuringsdatum() {
        return keuringsdatum;
    }

    public void setKeuringsdatum(LocalDate keuringsdatum) {
        this.keuringsdatum = keuringsdatum;
    }

    public Boolean getGoedgekeurd() {
        return goedgekeurd;
    }

    public void setGoedgekeurd(Boolean goedgekeurd) {
        this.goedgekeurd = goedgekeurd;
    }

    public Double getPrijs() {
        return prijs;
    }

    public void setPrijs(Double prijs) {
        this.prijs = prijs;
    }
}