package de.likeherotozero.entity;

import java.io.Serializable; 

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "LAND")
public class Land implements Serializable  {

    @Id
    @Column(name = "laendercode")
    private String laendercode;

    @Column(name = "name")
    private String name;

    public String getLaendercode() { return laendercode; }
    public void setLaendercode(String laendercode) { this.laendercode = laendercode; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}