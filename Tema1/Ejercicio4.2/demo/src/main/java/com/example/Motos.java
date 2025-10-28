package com.example;

import javax.xml.bind.annotation.*;
import java.util.List;

//We define the root of the XML that will contain several motorcycles, which will be "Motos" in our XML
@XmlRootElement(name = "Motos")
public class Motos {

    List<Moto> motos;


    public Motos() {
    }

    public List<Moto> getMotos() {
        return motos;
    }

    //We define that each element of the list is a "Moto" element in our XML
    @XmlElement(name = "Moto")
    public void setMotos(List<Moto> motos) {
        this.motos = motos;
    }

}
