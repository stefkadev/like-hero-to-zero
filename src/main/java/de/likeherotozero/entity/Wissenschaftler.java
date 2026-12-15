package de.likeherotozero.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "WISSENSCHAFTLER")
public class Wissenschaftler implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "benutzername")
    private String benutzername;

    @Column(name = "passwort_hash")
    private String passwortHash;

    @Column(name = "name")
    private String name;

    public Integer getId() { return id; }

    public String getBenutzername() { return benutzername; }
    public void setBenutzername(String benutzername) { this.benutzername = benutzername; }

    public String getPasswortHash() { return passwortHash; }
    public void setPasswortHash(String passwortHash) { this.passwortHash = passwortHash; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}