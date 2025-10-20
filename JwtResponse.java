package com.samjsn.samjsn.dto;

public class JwtResponse {

    private String token;
    private String type = "Bearer";
    private String gebruikersnaam;

    public JwtResponse(String token, String gebruikersnaam) {
        this.token = token;
        this.gebruikersnaam = gebruikersnaam;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getGebruikersnaam() {
        return gebruikersnaam;
    }

    public void setGebruikersnaam(String gebruikersnaam) {
        this.gebruikersnaam = gebruikersnaam;
    }
}