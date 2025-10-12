package com.samjsn.samjsn.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "autos")
public class Auto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String kenteken;

    @Column(nullable = false)
    private String merk;

    @Column(nullable = false)
    private String model;

    @Column(nullable = false)
    private Integer bouwjaar;

    private String autopapierenPad;

    @ManyToOne
    @JoinColumn(name = "klant_id", nullable = false)
    private Klant klant;

    @OneToMany(mappedBy = "auto", cascade = CascadeType.ALL)
    private List<Reparatie> reparaties = new ArrayList<>();

    @OneToMany(mappedBy = "auto", cascade = CascadeType.ALL)
    private List<Keuring> keuringen = new ArrayList<>();

    public Auto() {
    }

    public Auto(String kenteken, String merk, String model, Integer bouwjaar, Klant klant) {
        this.kenteken = kenteken;
        this.merk = merk;
        this.model = model;
        this.bouwjaar = bouwjaar;
        this.klant = klant;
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

    public String getAutopapierenPad() {
        return autopapierenPad;
    }

    public void setAutopapierenPad(String autopapierenPad) {
        this.autopapierenPad = autopapierenPad;
    }

    public Klant getKlant() {
        return klant;
    }

    public void setKlant(Klant klant) {
        this.klant = klant;
    }

    public List<Reparatie> getReparaties() {
        return reparaties;
    }

    public void setReparaties(List<Reparatie> reparaties) {
        this.reparaties = reparaties;
    }

    public List<Keuring> getKeuringen() {
        return keuringen;
    }

    public void setKeuringen(List<Keuring> keuringen) {
        this.keuringen = keuringen;
    }
}