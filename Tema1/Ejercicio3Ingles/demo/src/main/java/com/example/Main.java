package com.example;

import java.io.IOException;

import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;

import org.xml.sax.SAXException;

public class Main {
    public static void main(String[] args) {

        //Start the execution with a try-catch to handle possible exceptions that may arise during XML parsing.
        try {
            //Is created a SAXParserFactory instance using the newInstance() method, which is the standard way to obtain the appropriate implementation.
            SAXParserFactory factory = SAXParserFactory.newInstance();
 
            //We ask the factory to create a SAXParser, which is the object that will actually handle the XML parsing.
            SAXParser parser = factory.newSAXParser();
 
            //Is created an instance of the handler that will contain all the logic for SAX events.
            LibroHandler handler = new LibroHandler();
            //The parser analyzes the Motos.xml file using the handler to handle the SAX events generated during parsing.
            parser.parse("Motos.xml", handler);
 
            //If any exception occurs during the parsing process, it is caught here and the error message is printed.
        } catch (ParserConfigurationException | SAXException | IOException ex) {
            System.out.println(ex.getMessage());
        }

    }
}
