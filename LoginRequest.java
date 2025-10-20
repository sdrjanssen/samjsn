package com.samjsn.samjsn.dto;

import jakarta.validation.constraints.NotBlank;

public class LoginRequest {

    @NotBlank(message = "Gebruikersnaam is verplicht")
    private String gebruikersnaam;

    @NotBlank(message = "Wachtwoord is verplicht")
    private String wachtwoord;

    public LoginRequest() {
    }

    public String getGebruikersnaam() {
        return gebruikersnaam;
    }

    public void setGebruikersnaam(String gebruikersnaam) {
        this.gebruikersnaam = gebruikersnaam;
    }

    public String getWachtwoord() {
        return wachtwoord;
    }

    public void setWachtwoord(String wachtwoord) {
        this.wachtwoord = wachtwoord;
    }
}