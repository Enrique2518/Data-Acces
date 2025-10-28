package com.example;

import java.io.IOException;

import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;

import org.xml.sax.SAXException;

public class Main {
    public static void main(String[] args) {

        //Iniciamos la ejecucion con un try catch para manejar posibles excepciones que puedan surgir durante el parseo del XML.
        try {
            //Creammos una instancia SAXParserFactory usando el metodo newInstance(), que es la forma estandar de obtener la implementacion apropiada.
            SAXParserFactory factory = SAXParserFactory.newInstance();
 
            //Pedimos al factory que nos cree un SAXParser, que es el objeto que realmente se encargara de parsear el XML.
            SAXParser parser = factory.newSAXParser();
 
            //Creamos una instancia del handler que contendra toda la logica para los eventos SAX.
            LibroHandler handler = new LibroHandler();
            //El parser analiza el archivo Motos.xml usando handler para manejar los eventos SAX generados durante el parseo.
            parser.parse("Motos.xml", handler);
 
            //Si ocurre alguna excepcion durante el proceso de parseo, se captura aqui y se imprime el mensaje de error.
        } catch (ParserConfigurationException | SAXException | IOException ex) {
            System.out.println(ex.getMessage());
        }

    }
}
