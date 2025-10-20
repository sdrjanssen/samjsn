package com.samjsn.samjsn.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class AutoDto {

    private Long id;

    @NotBlank(message = "Kenteken is verplicht")
    private String kenteken;

    @NotBlank(message = "Merk is verplicht")
    private String merk;

    @NotBlank(message = "Model is verplicht")
    private String model;

    @NotNull(message = "Bouwjaar is verplicht")
    private Integer bouwjaar;

    @NotNull(message = "Klant ID is verplicht")
    private Long klantId;

    private String autopapierenPad;

    public AutoDto() {
    }

    public AutoDto(Long id, String kenteken, String merk, String model, Integer bouwjaar, Long klantId, String autopapierenPad) {
        this.id = id;
        this.kenteken = kenteken;
        this.merk = merk;
        this.model = model;
        this.bouwjaar = bouwjaar;
        this.klantId = klantId;
        this.autopapierenPad = autopapierenPad;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getKenteken() {
        return kenteken;
    }

    public void setKenteken(String kenteken) {
        this.kenteken = kenteken;
    }

    public String getMerk() {
        return merk;
    }

    public void setMerk(String merk) {
        this.merk = merk;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public Integer getBouwjaar() {
        return bouwjaar;
    }

    public void setBouwjaar(Integer bouwjaar) {
        this.bouwjaar = bouwjaar;
    }

    public Long getKlantId() {
        return klantId;
    }

    public void setKlantId(Long klantId) {
        this.klantId = klantId;
    }

    public String getAutopapierenPad() {
        return autopapierenPad;
    }

    public void setAutopapierenPad(String autopapierenPad) {
        this.autopapierenPad = autopapierenPad;
    }
}