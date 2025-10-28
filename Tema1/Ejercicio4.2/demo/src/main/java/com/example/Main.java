package com.example;

import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;

import javax.xml.bind.JAXBContext;
//This is for creating files with JAXB
// import javax.xml.bind.Marshaller;
import javax.xml.bind.Unmarshaller;

public class Main {
    public static void main(String[] args) {
        leerXML();
    }

    public static void leerXML(){
        try {
            //We create a context that points to the Motos class
            JAXBContext context = JAXBContext.newInstance(Motos.class);
            //We create the unmarshaller that will allow us to read the XML file
            Unmarshaller unmarshaller = context.createUnmarshaller();

            //We read the XML file and unmarshal it into an object of the Motos class
            Motos motos = (Motos)unmarshaller.unmarshal(new File("Motos.xml"));

            //We create an ArrayList of Motos to store the motorcycles and later write our txt file
            List<Moto> listaMotos = new ArrayList<>();

            //We go through the list of motorcycles read from the XML, display them on the console, and add them to the ArrayList listaMotos
            for (Moto moto : motos.getMotos()) {
                //Write the txt file
                //Assign values to the motorcycle
                moto.setMarca(moto.getMarca());
                moto.setModelo(moto.getModelo());
                moto.setAnyo(moto.getAnyo());
                moto.setColor(moto.getColor());
                moto.setCilindrada(moto.getCilindrada());
                //Read to console
                System.out.println("Marca: " + moto.getMarca());
                System.out.println("Modelo: " + moto.getModelo());
                System.out.println("Año: " + moto.getAnyo());
                System.out.println("Color: " + moto.getColor());
                System.out.println("Cilindrada: " + moto.getCilindrada());
                listaMotos.add(moto);
                System.out.println("---------------------------");} {
            }


            //Create a txt file with XML format using JAXB
            // //We create a context that points to the Motos class
            // JAXBContext context2 = JAXBContext.newInstance(Motos.class);
            // //We create the marshaller that will allow us to write the txt file in txt format
            // Marshaller marshaller = context2.createMarshaller();
            // //Prepare the XML format
            // marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
            // //Performs the conversion from object to XML and writes it to the file motosTexto.txt
            // marshaller.marshal(motos, new File("D:\\4.Acceso a datos\\Tema1\\Ejercicio4.2\\motosTexto.txt"));

            //We create the txt file where we will write the motorcycle data
            FileWriter writer = new FileWriter("resultadoMotos.txt");

            //We go through the list of motorcycles and write their data to the txt file
            for (Moto moto : listaMotos) {
                //We create the output format for the txt file
                writer.write(moto.toString() + System.lineSeparator());
            }
            //We close the txt file
            writer.close();

        //Exception catch block
        } catch (Exception e) {
            //If there is an error, we display it on the console
            System.err.println("Error al leer el archivo XML: " + e.getMessage());
        }
    }

}
