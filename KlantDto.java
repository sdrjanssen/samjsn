package com.samjsn.samjsn.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class KlantDto {

    private Long id;

    @NotBlank(message = "Naam is verplicht")
    private String naam;

    @NotBlank(message = "Telefoonnummer is verplicht")
    private String telefoonnummer;

    @NotBlank(message = "Email is verplicht")
    @Email(message = "Email moet geldig zijn")
    private String email;

    public KlantDto() {
    }

    public KlantDto(Long id, String naam, String telefoonnummer, String email) {
        this.id = id;
        this.naam = naam;
        this.telefoonnummer = telefoonnummer;
        this.email = email;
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

    public String getTelefoonnummer() {
        return telefoonnummer;
    }

    public void setTelefoonnummer(String telefoonnummer) {
        this.telefoonnummer = telefoonnummer;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}