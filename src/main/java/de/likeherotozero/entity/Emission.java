package de.likeherotozero.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "EMISSION")
public class Emission implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "laendercode")
    private Land land;

    @Column(name = "jahr")
    private Integer jahr;

    @Column(name = "wert_mt")
    private BigDecimal wertMt;

    @ManyToOne
    @JoinColumn(name = "geaendert_von")
    private Wissenschaftler geaendertVon;

    @Column(name = "geaendert_am")
    private LocalDateTime geaendertAm;

    public Long getId() { return id; }

    public Land getLand() { return land; }
    public void setLand(Land land) { this.land = land; }

    public Integer getJahr() { return jahr; }
    public void setJahr(Integer jahr) { this.jahr = jahr; }

    public BigDecimal getWertMt() { return wertMt; }
    public void setWertMt(BigDecimal wertMt) { this.wertMt = wertMt; }

    public Wissenschaftler getGeaendertVon() { return geaendertVon; }
    public void setGeaendertVon(Wissenschaftler geaendertVon) { this.geaendertVon = geaendertVon; }

    public LocalDateTime getGeaendertAm() { return geaendertAm; }
    public void setGeaendertAm(LocalDateTime geaendertAm) { this.geaendertAm = geaendertAm; }
}