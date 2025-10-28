package com.example;

import java.io.File;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class Main {
    public static void main(String[] args) {
        
        //Craeamos el objeto Main
        Main m = new Main();

        //Creamos el objeto File
        File fichero = new File("Coches.xml");
        //Abrimos el fichero XML
        Document doc = m.abrir_XML(fichero);
        if (doc != null) {
            System.out.println("Fichero XML abierto correctamente");
            String salida = m.recorrerDom(doc);
            System.out.println(salida);
        } else {
            System.out.println("Error al abrir el fichero XML");
        }

    }

    //Creamos un metodo para abrir el fichero XML
    public Document abrir_XML(File fichero) {
        //Creamos el objeto Document
        Document doc = null;
        try {
            //Creamos el objeto DocumentBuilderFactory
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            //Configuramos el objeto factory para que no tenga en cuenta los espacios en blanco y los comentarios
            factory.setIgnoringComments(true);
            factory.setIgnoringElementContentWhitespace(true);
            //Creamos el objeto DocumentBuilder
            DocumentBuilder builder = factory.newDocumentBuilder();
            //Parseamos el fichero XML
            doc = builder.parse(fichero);
            //ASI AE VERIA AHORA MISMO NUESTRO XML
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
                //Esto es lo que nos devuelve doc de la liena de abajo
            return doc;
        } catch (Exception e) {
            //Si hay un error, lo mostramos por consola
            e.printStackTrace();
            return null;
        }
    }

    //Creamos un metodo para recorrer el DOM, el arbol de arriba que es nuestro doc.
    public String recorrerDom(Document doc) {
        //Creamos un array de String para almacenar la informacion de cada nodo ej-> Tesla, Model S, 2022, 1020, Eléctrico...
        String datos_nodo[] = null;
        //Creamos un String para almacenar toda la informacion de los nodos de todos los coches en un solo String
        String salida = "";
        //Creamos un objeto Node para recorrer los nodos
        Node node;
        //Obtenemos el nodo raiz que es "coches"
        Node raiz = doc.getFirstChild();
        //Obtenemos la lista de nodos hijos del nodo raiz que son los nodos "coche"
        NodeList nodelist = raiz.getChildNodes();
        //Recorremos la lista de nodos
        for(int i=0; i<nodelist.getLength(); i++){
            //Obtenemos el nodo coche actual de la lista de nodos hijos del nodo raiz "coches"
            node = nodelist.item(i);
            //Si el node que es "coche" es un nodo elemento, es decir tiene atributos dentro de si y este es igual a ELEMENT_NODE seguimos el proceso.
            //Si el nodo fuese un atributo como marca del coche no se seguiria el proceso.
            //Si tuviesemos otro elemento dentro de nuestro elemento es decir coch(4X4, deportivos, hibridos...) se seguiria el proceso pero habria que crear otro bucle y condicional.
            if (node.getNodeType() == Node.ELEMENT_NODE) {
                //Llamamos al metodo procesarCoche y almacenamos la informacion del nodo coche en el array datos_nodo
                datos_nodo = procesarCoche(node);
                //En el String salida ponemos la informacion del nodo coche actual
                salida = salida + "\nMarca: " + datos_nodo[0] + "\nModelo: " + datos_nodo[1] + "\nAño de fabricación: " + datos_nodo[2] + "\nPotencia: " + datos_nodo[3] + "\nTipo: " + datos_nodo[4] +  "\nRueda: " + datos_nodo[5] + "\n\n";
            }
        }
        //Devolvemos el String salida con la informacion de todos los nodos coche
        return salida;
    }

    //Creamos un metodo para procesar cada nodo coche y obtener la informacion de sus nodos hijos
    protected String[] procesarCoche(Node node) {
        //Creamos un array de String para almacenar la informacion de los nodos hijos del nodo coche
        String datos_nodo[] = new String[node.getChildNodes().getLength()];
        //Creamos un objeto Node para recorrer los nodos hijos del nodo coche
        Node ntemp = null;
        //Creamos un contador para almacenar la posicion del array datos_nodo
        int contador = 0;

        //Obtenemos la lista de nodos hijos del nodo coche
        NodeList nodelist = node.getChildNodes();
        //Recorremos la lista de nodos hijos del nodo coche
        for(int i=0; i<nodelist.getLength(); i++){
            //Obtenemos el nodo hijo actual de la lista de nodos hijos del nodo coche
            ntemp = nodelist.item(i);
            //Si el nodo hijo es un nodo elemento (marca, modelo, anio_fabricacion, potencia, tipo) almacenamos su valor en el array datos_nodo
            if (ntemp.getNodeType() == Node.ELEMENT_NODE) {
                //Almacenamos el valor del nodo hijo en la posicion del array datos_nodo indicada por el contador
                datos_nodo[contador] = ntemp.getTextContent();
                //Incrementamos el contador
                contador++;
                }
            }
            //Devolvemos el array datos_nodo con la informacion de los nodos hijos del nodo coche.
            return datos_nodo;
    }
}