package com.example;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

//Declaramos la clase LibroHandler que extiende de DefaultHandler, lo que significa que vamos a manejar eventos SAX.
public class LibroHandler extends DefaultHandler {

    //Creamos la variable privada de tipo StringBuilder que la llamaremos value, que se utiliza para acumular el contenido textual de un elemento XML. StringBuilder es eficiente para concatenar texto.
    private StringBuilder value;

    //Creamos las variables de los elementos que hay dentro de las etiquetas <moto></moto> para guardar la información y crear los archivos .txt
    private String marca;
    private String modelo;
    private String año;
    private String color;
    private String cilindrada;

    //Creammos un cosntructor de la clase LibroHandler, que inicia la variable value como un nuevo StringBuilder.
    public LibroHandler() {
        this.value = new StringBuilder();
    }

    //Sobrescribimos el primer metodo que será startElement, este metodo nos encontrara la etiqueta de apertura de nuestro elemento XML <motos>. Los parametros que reciben son uri(Identifica a qué espacio de nombres pertenece la etiqueta.), localName(nombre local del elemento), qName(nombre tal cual aparece en el XML) y attributes(atributos del elemento, si los tiene).
    @Override
    public void startElement(String uri, String localName,
            String qName, Attributes attributes)
            //Ponemos un throws SAXException para manejar posibles excepciones relacionadas con SAX.
            throws SAXException {
        
        //Ponemos en valor de 0 a la longitud de nuestro StringBuilder value, para limpiar cualquier contenido previo y preparalo para recoger el siguiente elemento de nuestro XML que sera <moto>.
        this.value.setLength(0);
    }

    //Sobrescribimos el metodo characters, llamado para cuando encuentra texto de un elemento entre etiquetas de apertura(<>) y cierre(</>). Los parametros que recibe son ch[](array de caracteres que contendra el texto), start(posicion donde comienza el texto del array) y length(nummero de caracteres en el texto).
    @Override
    public void characters(char ch[], int start, int length)
            //Ponemos un throws SAXException para manejar posibles excepciones relacionadas con SAX.
            throws SAXException {
        
        //Añadimos el texto encontrado al StringBuilder value, utilizando el metodo append para agregar los caracteres desde la posicion start y con la longitud length.
        this.value.append(ch, start, length);
    }

    //Sobrescribimos el metodo endElement, que es lo mismo que startElement pero cuando se encuentra la etiqueta de cierre en el XML que sera </motos>.
    @Override
    public void endElement(String uri, String localName, String qName)
            //Ponemos un throws SAXException para manejar posibles excepciones relacionadas con SAX.
            throws SAXException {

        //Usamos un switch sobre el parametro qName, que segun el nombre del elemento XML que cierra, ejecuta diferentes acciones.
        switch (qName) {
            //Si se cierra un elemento moto, imprimimos una linea en blanco para que haya separacion entre cada moto en la salida de la terminal.
            case "Moto":
                System.out.println("");
                break;
            //Si un elemento es cerrado </Marca>, imprimira "Marca:" seguido del contenido del texto que este entre las etiquetas <Marca> y </Marca>y a parte nos guardamos la informacion dentro de nuestra variable marca, Lo mismo para los demas casos.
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

                //Utilizamos el metodo guardarEnFitxer() para guardar la informacion de cada moto en su respectivo archivo .txt
                guardarEnFitxer();
                break;
        }
 
    }

    //Creamos el metodo privado guardarEnFitxer() para que podamos crear los archivos .txt con la informacion de cada moto segun su año.
    private void guardarEnFitxer() {
        //Creamos la variable nomFitxer que sera el nombre de nuestros archivos .txt dependiendo de su año de la moto.
        String nomFitxer = año + ".txt";

        //Usamos un try con parametros para manejar posibles excepciones de entrada/salida al escribir en el archivo.
        try {
            //Creamos un BufferedWriter para renderizar nuestro FileWritter donde vamos a escribir todos los datos del XML en nuestro archivo .txt
            BufferedWriter writer = new BufferedWriter(new FileWriter(nomFitxer, true));
            //Escribimos con el metodo write de los BufferedWriter cada valor de los elementos de moto y le damos un espacio de linea con el metodo newLine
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
            //Cerramos el BufferedWriter
            writer.close();
            //Manejamos excepciones con el catch que si hay algun error nnos imprimira este mensaje por consola.
        } catch (IOException e) {
            System.out.println("Error escrivint al fitxer " + nomFitxer + ": " + e.getMessage());
        }
    }

}
