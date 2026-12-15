package de.likeherotozero.controller;

import java.io.Serializable;
import java.util.List;

import de.likeherotozero.dao.EmissionDAO;
import de.likeherotozero.entity.Emission;
import de.likeherotozero.entity.Land;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named
@ViewScoped
public class EmissionController implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private EmissionDAO emissionDAO;

    private List<Land> laender;
    private String ausgewaehlterCode;
    private Emission aktuelleEmission;
    private boolean keineDaten;

    @PostConstruct
    public void init() {
        laender = emissionDAO.findAlleLaender();
    }

    /** Wird aufgerufen, sobald ein Land gewählt wurde (per Ajax). */
    public void landGewaehlt() {
        if (ausgewaehlterCode == null || ausgewaehlterCode.isEmpty()) {
            aktuelleEmission = null;
            keineDaten = false;
            return;
        }
        aktuelleEmission = emissionDAO.findAktuellsteEmission(ausgewaehlterCode);
        keineDaten = (aktuelleEmission == null);
    }

    public List<Land> getLaender() { return laender; }

    public String getAusgewaehlterCode() { return ausgewaehlterCode; }
    public void setAusgewaehlterCode(String ausgewaehlterCode) { this.ausgewaehlterCode = ausgewaehlterCode; }

    public Emission getAktuelleEmission() { return aktuelleEmission; }

    public boolean isKeineDaten() { return keineDaten; }
}