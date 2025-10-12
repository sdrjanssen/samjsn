package com.samjsn.samjsn.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "keuringen")
public class Keuring {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "auto_id", nullable = false)
    private Auto auto;

    @Column(nullable = false)
    private LocalDate keuringsdatum;

    @Column(nullable = false)
    private Boolean goedgekeurd = false;

    @Column(nullable = false)
    private Double prijs = 45.0;

    @OneToMany(mappedBy = "keuring", cascade = CascadeType.ALL)
    private List<Tekortkoming> tekortkomingen = new ArrayList<>();

    public Keuring() {
    }

    public Keuring(Auto auto, LocalDate keuringsdatum) {
        this.auto = auto;
        this.keuringsdatum = keuringsdatum;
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

    public LocalDate getKeuringsdatum() {
        return keuringsdatum;
    }

    public void setKeuringsdatum(LocalDate keuringsdatum) {
        this.keuringsdatum = keuringsdatum;
    }

    public Boolean getGoedgekeurd() {
        return goedgekeurd;
    }

    public void setGoedgekeurd(Boolean goedgekeurd) {
        this.goedgekeurd = goedgekeurd;
    }

    public Double getPrijs() {
        return prijs;
    }

    public void setPrijs(Double prijs) {
        this.prijs = prijs;
    }

    public List<Tekortkoming> getTekortkomingen() {
        return tekortkomingen;
    }

    public void setTekortkomingen(List<Tekortkoming> tekortkomingen) {
        this.tekortkomingen = tekortkomingen;
    }
}
