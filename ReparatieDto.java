package com.samjsn.samjsn.dto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public class ReparatieDto {

    private Long id;

    @NotNull(message = "Auto ID is verplicht")
    private Long autoId;

    @NotNull(message = "Startdatum is verplicht")
    private LocalDate startdatum;

    @NotNull(message = "Status is verplicht")
    private String status;

    private Double totaalprijs;

    public ReparatieDto() {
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

    public LocalDate getStartdatum() {
        return startdatum;
    }

    public void setStartdatum(LocalDate startdatum) {
        this.startdatum = startdatum;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Double getTotaalprijs() {
        return totaalprijs;
    }

    public void setTotaalprijs(Double totaalprijs) {
        this.totaalprijs = totaalprijs;
    }
}