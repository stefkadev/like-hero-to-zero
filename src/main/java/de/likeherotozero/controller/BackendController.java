package de.likeherotozero.controller;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Year;
import java.util.List;

import de.likeherotozero.dao.EmissionDAO;
import de.likeherotozero.entity.Emission;
import de.likeherotozero.entity.Land;
import de.likeherotozero.session.CurrentUser;
import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named
@ViewScoped
public class BackendController implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private EmissionDAO emissionDAO;

    @Inject
    private CurrentUser currentUser;

    private List<Land> laender;
    private String ausgewaehlterCode;
    private List<Emission> emissionen = List.of();
    private Integer jahr;
    private BigDecimal wert;

    @PostConstruct
    public void init() {
        laender = emissionDAO.findAlleLaender();
    }

    /** Lädt die Werte des gewählten Landes (per Ajax). */
    public void landGewaehlt() {
        if (ausgewaehlterCode == null || ausgewaehlterCode.isEmpty()) {
            emissionen = List.of();
        } else {
            emissionen = emissionDAO.findByLand(ausgewaehlterCode);
        }
        jahr = null;
        wert = null;
    }

    /** Speichert den eingegebenen Wert (Ergänzung oder Korrektur). */
    public String speichern() {
        boolean korrektur = emissionDAO.speichern(
                ausgewaehlterCode, jahr, wert, currentUser.getWissenschaftler());

        String text = korrektur
                ? "Der Wert für " + jahr + " wurde korrigiert."
                : "Der Wert für " + jahr + " wurde ergänzt.";
        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_INFO, text, null));

        emissionen = emissionDAO.findByLand(ausgewaehlterCode);
        jahr = null;
        wert = null;
        return null;
    }

    /** Obergrenze für gültige Jahre (laufendes Jahr). */
    public int getAktuellesJahr() {
        return Year.now().getValue();
    }

    public List<Land> getLaender() { return laender; }

    public String getAusgewaehlterCode() { return ausgewaehlterCode; }
    public void setAusgewaehlterCode(String ausgewaehlterCode) { this.ausgewaehlterCode = ausgewaehlterCode; }

    public List<Emission> getEmissionen() { return emissionen; }

    public Integer getJahr() { return jahr; }
    public void setJahr(Integer jahr) { this.jahr = jahr; }

    public BigDecimal getWert() { return wert; }
    public void setWert(BigDecimal wert) { this.wert = wert; }
}