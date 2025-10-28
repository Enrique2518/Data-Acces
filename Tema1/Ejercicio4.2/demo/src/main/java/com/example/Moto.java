package com.example;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

//Define the order of the elements that will be read from our motorcycle XML
@XmlType(propOrder = { "marca", "modelo", "anyo", "color", "cilindrada" })
public class Moto {

    private String marca;
    private String modelo;
    private int anyo;
    private String color;
    private String cilindrada;

    public Moto() {
    }

    //Define each element of the motorcycle XML
    @XmlElement(name = "Marca")
    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    @XmlElement(name = "Modelo")
    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    @XmlElement(name = "Año")
    public int getAnyo() {
        return anyo;
    }

    public void setAnyo(int anyo) {
        this.anyo = anyo;
    }

    @XmlElement(name = "Color")
    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    @XmlElement(name = "Cilindrada")
    public String getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(String cilindrada) {
        this.cilindrada = cilindrada;
    }


    @Override
    public String toString() {
        return
            " Marca='" + getMarca() + "'" +
            ", Modelo='" + getModelo() + "'" +
            ", Anyo='" + getAnyo() + "'" +
            ", Color='" + getColor() + "'" +
            ", Cilindrada='" + getCilindrada() + ".";
    }


}
