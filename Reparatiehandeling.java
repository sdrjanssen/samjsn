package com.samjsn.samjsn.model;

import jakarta.persistence.*;

@Entity
@Table(name = "reparatiehandelingen")
public class Reparatiehandeling {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String naam;

    @Column(nullable = false)
    private Double prijs;

    @ManyToOne
    @JoinColumn(name = "reparatie_id", nullable = false)
    private Reparatie reparatie;

    public Reparatiehandeling() {
    }

    public Reparatiehandeling(String naam, Double prijs, Reparatie reparatie) {
        this.naam = naam;
        this.prijs = prijs;
        this.reparatie = reparatie;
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

    public Reparatie getReparatie() {
        return reparatie;
    }

    public void setReparatie(Reparatie reparatie) {
        this.reparatie = reparatie;
    }
}
