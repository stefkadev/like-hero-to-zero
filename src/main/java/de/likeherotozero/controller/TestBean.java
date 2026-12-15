package de.likeherotozero.controller;

import de.likeherotozero.dao.EmissionDAO;
import de.likeherotozero.entity.Emission;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named
@RequestScoped
public class TestBean {

    @Inject
    private EmissionDAO emissionDAO;

    public String getNachricht() {
        Emission e = emissionDAO.findAktuellsteEmission("DEU");
        return e.getLand().getName() + " " + e.getJahr() + ": " + e.getWertMt() + " Mt CO2e";
    }
}