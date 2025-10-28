package com.example;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Unmarshaller;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try {
            JAXBContext context = JAXBContext.newInstance(Motos.class);

            Unmarshaller unmarshaller = context.createUnmarshaller();

            Motos motos = (Motos) unmarshaller.unmarshal(new File("motos.xml"));

            
            List<Moto> listaMotos = motos.getMotos();
            listaMotos.sort(Comparator.comparingInt(Moto::getAnyo));

            for (Moto moto : listaMotos) {
                System.out.println(moto);
            }

            FileWriter writer = new FileWriter("resultat_motos.txt");
            for (Moto moto : listaMotos) {
                writer.write(moto.toString() + System.lineSeparator());
            }
            writer.close();

            System.out.println("\nResultat guardat a resultat_motos.txt");

        } catch (JAXBException | IOException e) {
            e.printStackTrace();
        }
    }
}
