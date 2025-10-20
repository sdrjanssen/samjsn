package com.samjsn.samjsn.dto;

public class BonItemDto {

    private String naam;
    private Double prijs;
    private Double btw;
    private Double totaal;

    public BonItemDto(String naam, Double prijs, Double btw, Double totaal) {
        this.naam = naam;
        this.prijs = prijs;
        this.btw = btw;
        this.totaal = totaal;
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

    public Double getBtw() {
        return btw;
    }

    public void setBtw(Double btw) {
        this.btw = btw;
    }

    public Double getTotaal() {
        return totaal;
    }

    public void setTotaal(Double totaal) {
        this.totaal = totaal;
    }
}