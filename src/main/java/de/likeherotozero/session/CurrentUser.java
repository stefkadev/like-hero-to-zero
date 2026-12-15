package de.likeherotozero.session;

import java.io.Serializable;

import de.likeherotozero.entity.Wissenschaftler;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;

@Named
@SessionScoped
public class CurrentUser implements Serializable {

    private static final long serialVersionUID = 1L;

    private Wissenschaftler wissenschaftler;

    public void anmelden(Wissenschaftler w) { this.wissenschaftler = w; }

    public boolean isAngemeldet() { return wissenschaftler != null; }

    public Wissenschaftler getWissenschaftler() { return wissenschaftler; }

    public String getName() { return wissenschaftler == null ? "" : wissenschaftler.getName(); }
}