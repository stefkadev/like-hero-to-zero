package de.likeherotozero.controller;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;

@Named
@RequestScoped
public class TestBean {

    private String nachricht = "JSF und CDI laufen";

    public String getNachricht() {
        return nachricht;
    }
}