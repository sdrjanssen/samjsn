package com.samjsn.samjsn.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "reparaties")
public class Reparatie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "auto_id", nullable = false)
    private Auto auto;

    @Column(nullable = false)
    private LocalDate startdatum;

    @Column(nullable = false)
    private String status;

    private Double totaalprijs = 0.0;

    @OneToMany(mappedBy = "reparatie", cascade = CascadeType.ALL)
    private List<Reparatiehandeling> reparatiehandelingen = new ArrayList<>();

    public Reparatie() {
    }

    public Reparatie(Auto auto, LocalDate startdatum, String status) {
        this.auto = auto;
        this.startdatum = startdatum;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Auto getAuto() {
        return auto;
    }

    public void setAuto(Auto auto) {
        this.auto = auto;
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

    public List<Reparatiehandeling> getReparatiehandelingen() {
        return reparatiehandelingen;
    }

    public void setReparatiehandelingen(List<Reparatiehandeling> reparatiehandelingen) {
        this.reparatiehandelingen = reparatiehandelingen;
    }
}