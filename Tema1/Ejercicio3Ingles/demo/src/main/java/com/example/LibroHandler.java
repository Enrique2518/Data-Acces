package com.example;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

//We declare the LibroHandler class that extends DefaultHandler, which means is going to handle SAX events.
public class LibroHandler extends DefaultHandler {

    //Is created a private variable of type StringBuilder called value, which is used to accumulate the textual content of an XML element. StringBuilder is efficient for concatenating text.
    private StringBuilder value;

    //Is created variables for the elements inside the <moto></moto> tags to store the information and create the .txt files.
    private String marca;
    private String modelo;
    private String año;
    private String color;
    private String cilindrada;

    //Is created a constructor for the LibroHandler class, which initializes the value variable as a new StringBuilder.
    public LibroHandler() {
        this.value = new StringBuilder();
    }

    //We override the first method, startElement. This method detects the opening tag of our XML element <motos>. The parameters it receives are uri (identifies which namespace the tag belongs to), localName (local name of the element), qName (name as it appears in the XML), and attributes (attributes of the element, if any).
    @Override
    public void startElement(String uri, String localName,
            String qName, Attributes attributes)
            //Add throws SAXException to handle possible SAX-related exceptions.
            throws SAXException {
        
        //We set the length of our StringBuilder value to 0 to clear any previous content and prepare it to collect the next element from our XML, which will be <moto>.
        this.value.setLength(0);
    }

    //We override the characters method, called when text is found between opening (<>) and closing (</>) tags of an element. The parameters it receives are ch[] (character array containing the text), start (position where the text begins in the array), and length (number of characters in the text).
    @Override
    public void characters(char ch[], int start, int length)
            //Add throws SAXException to handle possible SAX-related exceptions.
            throws SAXException {
        
        //Add the found text to the StringBuilder value, using the append method to add the characters starting from position start with the given length.
        this.value.append(ch, start, length);
    }

    //We override the endElement method, similar to startElement but triggered when the closing tag in the XML is found, which will be </motos>.
    @Override
    public void endElement(String uri, String localName, String qName)
            //Add throws SAXException to handle possible SAX-related exceptions.
            throws SAXException {

        //Use a switch statement on the qName parameter, which performs different actions depending on the name of the closed XML element.
        switch (qName) {
            //If a moto element is closed, we print a blank line to separate each moto in the terminal output.
            case "Moto":
                System.out.println("");
                break;
            //If an element </Marca> is closed, it will print "Marca:" followed by the text content between <Marca> and </Marca>, and also store the information in the marca variable. The same applies to the other cases.
            case "Marca":
                marca = this.value.toString();
                System.out.println("Marca: " + this.value.toString());
                break;
            case "Modelo":
                modelo = this.value.toString();  
                System.out.println("Modelo: " + this.value.toString());
                break;
            case "Año":
                año = this.value.toString();
                System.out.println("Año: " + this.value.toString());
                break;
            case "Color":
                color = this.value.toString();
                System.out.println("Color: " + this.value.toString());
                break;
            case "Cilindrada":
                cilindrada = this.value.toString();
                System.out.println("Cilindrada: " + this.value.toString());

                //Use the guardarEnFitxer() method to save the information of each moto into its corresponding .txt file.
                guardarEnFitxer();
                break;
        }
 
    }

    //Is created the private method guardarEnFitxer() to generate .txt files with the information of each moto according to its year.
    private void guardarEnFitxer() {
        //Is created the variable nomFitxer, which will be the name of our .txt files depending on the moto's year.
        String nomFitxer = año + ".txt";

        //Use a try-with-resources block to handle possible input/output exceptions when writing to the file.
        try {
            //Is created a BufferedWriter to wrap our FileWriter, which will write all the XML data to our .txt file.
            BufferedWriter writer = new BufferedWriter(new FileWriter(nomFitxer, true));
            //We write each moto element value using the write method of BufferedWriter and add line breaks with the newLine method.
            writer.write("Marca: " + marca);
            writer.newLine();
            writer.write("Modelo: " + modelo);
            writer.newLine();
            writer.write("Año: " + año);
            writer.newLine();
            writer.write("Color: " + color);
            writer.newLine();
            writer.write("Cilindrada: " + cilindrada);
            writer.newLine();
            writer.newLine();
            //Cclose the BufferedWriter.
            writer.close();
            //Handle exceptions with a catch block, printing this message to the console if an error occurs.
        } catch (IOException e) {
            System.out.println("Error escrivint al fitxer " + nomFitxer + ": " + e.getMessage());
        }
    }

}
