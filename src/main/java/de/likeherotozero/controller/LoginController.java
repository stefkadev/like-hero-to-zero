package de.likeherotozero.controller;

import java.io.Serializable;

import de.likeherotozero.dao.WissenschaftlerDAO;
import de.likeherotozero.entity.Wissenschaftler;
import de.likeherotozero.session.CurrentUser;
import de.likeherotozero.util.PasswortHasher;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.servlet.http.HttpServletRequest;

@Named
@ViewScoped
public class LoginController implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private WissenschaftlerDAO wissenschaftlerDAO;

    @Inject
    private CurrentUser currentUser;

    private String benutzername;
    private String passwort;

    public String login() {
        Wissenschaftler w = wissenschaftlerDAO.findByBenutzername(benutzername);
        if (w == null || !PasswortHasher.pruefe(passwort, w.getPasswortHash())) {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(
                    FacesMessage.SEVERITY_ERROR, "Benutzername oder Passwort ist falsch.", null));
            return null;
        }
        HttpServletRequest request = (HttpServletRequest)
                FacesContext.getCurrentInstance().getExternalContext().getRequest();
        request.changeSessionId();
        currentUser.anmelden(w);
        return "/backend/datenpflege.xhtml?faces-redirect=true";
    }

    public String logout() {
        FacesContext.getCurrentInstance().getExternalContext().invalidateSession();
        return "/index.xhtml?faces-redirect=true";
    }

    public String getBenutzername() { return benutzername; }
    public void setBenutzername(String benutzername) { this.benutzername = benutzername; }

    public String getPasswort() { return passwort; }
    public void setPasswort(String passwort) { this.passwort = passwort; }
}