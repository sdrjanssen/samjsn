package com.samjsn.samjsn.model;

import jakarta.persistence.*;

@Entity
@Table(name = "tekortkomingen")
public class Tekortkoming {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "keuring_id", nullable = false)
    private Keuring keuring;

    @Column(nullable = false)
    private String beschrijving;

    private Double geschatteKosten;

    public Tekortkoming() {
    }

    public Tekortkoming(Keuring keuring, String beschrijving, Double geschatteKosten) {
        this.keuring = keuring;
        this.beschrijving = beschrijving;
        this.geschatteKosten = geschatteKosten;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Keuring getKeuring() {
        return keuring;
    }

    public void setKeuring(Keuring keuring) {
        this.keuring = keuring;
    }

    public String getBeschrijving() {
        return beschrijving;
    }

    public void setBeschrijving(String beschrijving) {
        this.beschrijving = beschrijving;
    }

    public Double getGeschatteKosten() {
        return geschatteKosten;
    }

    public void setGeschatteKosten(Double geschatteKosten) {
        this.geschatteKosten = geschatteKosten;
    }
}