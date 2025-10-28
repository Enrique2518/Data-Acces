package com.example;

import java.io.File;

import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

public class Main2 {

    public static void main(String[] args) {
        //1. Creamos el Objeto main para iniciar nuestro programa.
        Main m2 = new Main();


    }

    //2.Creamos un metodo para abrir nuestro archivo XML en el visual studio code desde Java.
    public Document abrirXML(File fichero){
        //3.Creamos un documento vacio.
        Document doc = null;

        //4.Creamos un try catch para probar si nuestro programa abre bien nuestro archivo XML despues de factorizarlo y cosntruirlo para que lo lea nuestra maquina
        try {
            //5.Creamos el objeto factorizar para que nuestro archivo XML no pete si tiene espacios en blanco (que no son contenido real ej: saltos de línea o tabulaciones entre etiquetas) o comentarios
            DocumentBuilderFactory factorizar = DocumentBuilderFactory.newInstance();
            factorizar.setIgnoringComments(true);
            factorizar.setIgnoringElementContentWhitespace(true);
            //6.Creamos el objeto builder porque este es el verdadoro Objeto que va a leer y analizar nuesro archivo XML
            //7.El builder sera nuestro factorizar porque habremos transformado nuestro arbbol y ramas de informacion para leer el XML
            DocumentBuilder builder = factorizar.newDocumentBuilder();
            //8.Lo que hacemos ahora esque nuestro ducumento va a ser igual a nuestro builder que es el que lee y analiza el XML
            doc = builder.parse(fichero);
            //9. ASI AE VERIA AHORA MISMO NUESTRO XML que es fichero.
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
                //10.Esto es lo que nos devuelve doc de la liena de abajo
            return doc;
            //11.Creamos una excepcion por si no se puede abrir el archivo
        } catch (Exception e) {
            //12.Si no se abre el archivo nos mostrara este mensaje
            System.out.println("No se peude abrir el archivo");
            //13.Nos deveuelve null
            return null;
        }
    }

    //14.Creamos un metodo para recorrer el Arbol Dom de nuestro archivo XML
    public String recorrerDom(Document doc){
        //13.Creamos un String donde guardaremos el mensjae con la informacion de todos los coches con sus marcas, modelos...
        String salida = "";
        //14.Cramos un Array de Strings donde guardar la informacion de cada atributo de cada coche es decir Tesla, ModelS, Ford, Mustang...
        String listaNodos[] = null;
        //15.Creamos un node donde sacaremos el node padre y con el recorreremos todo nuestro arbol Dom del XML es decir raiz ahora mismo es igual a coches
        //Estamos en que raiz = "coches"
        Node raiz = doc.getFirstChild();
        //16.Obtenemos los nodos hijos de nuestra raiz "coches" que sera cada uno de los "coche" que hay en nuestro xml
        NodeList nodelist = raiz.getChildNodes();
        //17.Creamos un nodo que sera una variable para meter el coche uno por uno aqui dentro para recorrelos todos y leer la infomacion que hay dentro de cada "coche"
        Node coche;
        //18.Recorremos el nodelist que seran todos los "coche" con un bucle
        for (int i = 0; i < nodelist.getLength(); i++) {
            //19.Obtenemos el primer nodo de nuestra lista de nodo de la raiz "coches", es decir cogemos el primer coche.
            coche = nodelist.item(i);
            //20.Creamos una condicion que leea que si el coche(nodo) es un elemento de el nodo raiz "coches" seguimos con el proceso de la condicion que hay dentro de ella, si no fuese un elemento y fuese un atributo, no continuaria el proceso, porque habria que poner node.ATTRIBUTE_NODE seguiria pero queremos que sea un elemento.
            if (coche.getNodeType() == Node.ELEMENT_NODE) {
                //21.Llamamos al metodo procesar el nodo para que nos leea toda la informacion de nuestro elemento y introduzca todos los datos en nuestro array de String que creamos anteriormente.
                listaNodos = procesarCoche(coche);
                //22.En nuestra variable salida imprimimos todos los elementos de nuestro nodo "coche", uno por uno, porque tenemos mas de un coche.
                salida = salida + "\nMarca: " + listaNodos[0] + "\nModelo: " + listaNodos[1] + "\nAño de fabricación: " + listaNodos[2] + "\nPotencia: " + listaNodos[3] + "\nTipo: " + listaNodos[4] +  "\nRueda: " + listaNodos[5] + "\n\n";
            }
        }
        return salida;
    }


    //23.Creamos un ultimo metodo que nos sacara toda la informacion de los elementos de nuestro "coche" uno por uno.
    public String[] procesarCoche(Node node){
        //24.Creamos un array de String donde introduciremos todos los elementos hijos de coche y por ello ponemos tambien el lenght para saber su longitud.
        String datos_nodo[] = new String[node.getChildNodes().getLength()];
        //25.Creamos un objeto node que sera para introducir los elementos de "coche"
        Node elementosCoche = null;
        //26.Creamos un contador para ir recorriendo uno a uno los textos que hay dentro de los elementos de cada "coche" no el titulo elemento sino la informacion
        int conntador = 0;
        //27.Creamos un nodeList para localizar a todos los nodos hijos de nuestro nodo "coche"
        NodeList nodelist = node.getChildNodes();
        //28.Recorremos el nodelist con un bucle for con el limite de que sea igual el recorrido que la longitud del nodeList que hemos creado anteriormente ya que sera la longitud de la cantidad de elementos nodos que tenga "coche"
        for (int i = 0; i < nodelist.getLength(); i++) {
            //29.Introducimos uno a uno el primer elemento de la nodelist en nuestro nodo que tenia como valor null;
            elementosCoche = nodelist.item(i);
            //30.Creamso un acondicion que si elementosCoche es un nodo de tipo eelemento sigamoos con la linea de codigo que hay dentro, sino terminamos la condicion.
            if (elementosCoche.getNodeType() == Node.ELEMENT_NODE) {
                //31.Introducimos en nuestro array de String creado anteriormente el valor de cada uno le los valores de los elementos de "coche" es decir de Marca->Tesla, Modelo->Model S...
                datos_nodo[conntador] = elementosCoche.getTextContent();
                //32.Aumentamos el valor de contador para que vayamos al sihguiente elemento de nuestro array de Strings
                conntador++;
            }
        }
        //34.Devolvemos el array de String con toda la informacion del los elementos "coche"
        return datos_nodo;
    }
    
}
