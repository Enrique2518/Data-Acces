package com.example;

import javax.xml.bind.annotation.*;
import java.util.List;

@XmlRootElement(name = "Motos")
public class Motos {

    List<Moto> motos;


    public Motos() {
    }

    @XmlElement(name = "Moto")
    public List<Moto> getMotos() {
        return motos;
    }

    public void setMotos(List<Moto> motos) {
        this.motos = motos;
    }


    @Override
    public String toString() {
        return "{" +
            " motos='" + getMotos() + "'" +
            "}";
    }


}
