package com.example;

import java.io.File;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class Main {
    public static void main(String[] args) {
        
        //We create the Main object
        Main m = new Main();

        //We create the File object
        File fichero = new File("Coches.xml");
        //We open the XML file
        Document doc = m.abrir_XML(fichero);
        if (doc != null) {
            System.out.println("Fichero XML abierto correctamente");
            String salida = m.recorrerDom(doc);
            System.out.println(salida);
        } else {
            System.out.println("Error al abrir el fichero XML");
        }

    }

    //We create a method to open the XML file
    public Document abrir_XML(File fichero) {
        //We create the Document object
        Document doc = null;
        try {
            //We create the DocumentBuilderFactory object
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            //We configure the factory to ignore comments and whitespace
            factory.setIgnoringComments(true);
            factory.setIgnoringElementContentWhitespace(true);
            //We create the DocumentBuilder object
            DocumentBuilder builder = factory.newDocumentBuilder();
            //We parse the XML file
            doc = builder.parse(fichero);
            //THIS IS HOW OUR XML CURRENTLY LOOKS
            /*Element "coches"
            ├── Element "coche"
            │   ├── Element "marca" → "Tesla"
            │   ├── Element "modelo" → "Model S"
            │   ├── Element "anio_fabricacion" → "2022"
            │   ├── Element "potencia" → "1020"
            │   └── Element "tipo" → "Eléctrico"
            ├── Element "coche"
            │   ├── Element "marca" → "Ford"
            │   ├── Element "modelo" → "Mustang"
            │   ├── Element "anio_fabricacion" → "1969"
            │   ├── Element "potencia" → "290"
            │   └── Element "tipo" → "Deportivo"
            └── Element "coche"
                ├── Element "marca" → "Chevrolet"
                ├── Element "modelo" → "Camaro"
                ├── Element "anio_fabricacion" → "1970"
                ├── Element "potencia" → "360"
                └── Element "tipo" → "Deportivo"*/
            //This is what the doc object from the line below returns
            return doc;
        } catch (Exception e) {
            //If there is an error, we display it in the console
            e.printStackTrace();
            return null;
        }
    }

    //We create a method to traverse the DOM, the tree shown above which is our doc.
    public String recorrerDom(Document doc) {
        //We create a String array to store the information from each node e.g., Tesla, Model S, 2022, 1020, Eléctrico...
        String datos_nodo[] = null;
        //We create a String to store all the information from all car nodes in one single String
        String salida = "";
        //We create a Node object to traverse the nodes
        Node node;
        //We get the root node which is "coches"
        Node raiz = doc.getFirstChild();
        //We get the list of child nodes from the root node, which are the "coche" nodes
        NodeList nodelist = raiz.getChildNodes();
        //We loop through the list of nodes
        for(int i=0; i<nodelist.getLength(); i++){
            //We get the current "coche" node from the list of child nodes of the root "coches" node
            node = nodelist.item(i);
            //If the node "coche" is an element node, meaning it has attributes inside and its type is ELEMENT_NODE, we continue the process.
            //If the node were an attribute like the brand, we wouldn’t proceed.
            //If we had another element inside our element (e.g., coche types like 4x4, sports, hybrids...), we would proceed but need another loop and condition.
            if (node.getNodeType() == Node.ELEMENT_NODE) {
                //We call the method procesarCoche and store the node’s information in the datos_nodo array
                datos_nodo = procesarCoche(node);
                //In the salida String, we add the current car node’s information
                salida = salida + "\nMarca: " + datos_nodo[0] + "\nModelo: " + datos_nodo[1] + "\nAño de fabricación: " + datos_nodo[2] + "\nPotencia: " + datos_nodo[3] + "\nTipo: " + datos_nodo[4] +"\n\n";
            }
        }
        //We return the salida String with all the car nodes’ information
        return salida;
    }

    //We create a method to process each "coche" node and get the information from its child nodes
    protected String[] procesarCoche(Node node) {
        //We create a String array to store the information from the child nodes of the "coche" node
        String datos_nodo[] = new String[node.getChildNodes().getLength()];
        //We create a Node object to traverse the child nodes of the "coche" node
        Node ntemp = null;
        //We create a counter to track the position in the datos_nodo array
        int contador = 0;

        //We get the list of child nodes from the "coche" node
        NodeList nodelist = node.getChildNodes();
        //We loop through the list of child nodes of the "coche" node
        for(int i=0; i<nodelist.getLength(); i++){
            //We get the current child node from the list
            ntemp = nodelist.item(i);
            //If the child node is an element node (marca, modelo, anio_fabricacion, potencia, tipo), we store its value in the datos_nodo array
            if (ntemp.getNodeType() == Node.ELEMENT_NODE) {
                //We store the value of the child node in the datos_nodo array at the position indicated by the counter
                datos_nodo[contador] = ntemp.getTextContent();
                //We increment the counter
                contador++;
            }
        }
        //We return the datos_nodo array with the information from the child nodes of the "coche" node.
        return datos_nodo;
    }
}
