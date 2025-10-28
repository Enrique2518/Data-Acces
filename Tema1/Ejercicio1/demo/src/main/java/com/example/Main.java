package com.example;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // We create the Main object to be able to use the methods created to duplicate files.
        Main m = new Main();

        // We create the Scanner to ask for the file name.
        Scanner sc = new Scanner(System.in);

        // We ask via console for the name of the new file.
        System.out.println("Dime el nombre de tu fichero: ");
        // We input the file name.
        String nombre = sc.nextLine();

        // We create the condition to determine whether the file is text or binary.
        if (nombre.endsWith(".xml") || nombre.endsWith(".txt")){ 
            // If the file name ends in .xml or .txt, it is a text file.
            System.out.println("El fichero es de texto.");
            // We will use the method to duplicate text files. Explained below.
            m.DuplicarFicheroTexto(nombre);
        }else{
            // If the file name does not end in .xml or .txt, it is binary.
            System.out.println("El fichero es binario.");
            // We will use the method to duplicate binary files. Explained below.
            m.DuplicarFicheroBinario(nombre);
        }
        // We close the Scanner.
        sc.close();
    }

    // We create a method to duplicate text files.
    public void DuplicarFicheroTexto(String nombre){
        // We create the Scanner.
        Scanner sc = new Scanner(System.in);
        // We ask for the name of the new file.
        System.out.println("Dime el nombre para tu nuevo fichero: ");
        // We input the name of the new file via console.
        String nombre2 = sc.nextLine();
        // We use a try-catch for errors.
        try {
            // We read the file we created with the name "libros.xml".
            FileReader fichero = new FileReader(nombre);
            // We create the new file with the name we entered via console.
            FileWriter ficheroCopiado = new FileWriter(nombre2);
            // We read the original file character by character and write them into the new file.
            int caracter = fichero.read();
            // We create a while loop to read the original file until there are no more characters.
            while (caracter != -1) {
                // We write the character in the new file.
                ficheroCopiado.write(caracter);
                // We read the next character from the original file.
                caracter = fichero.read();
            }
            // We close the files and the Scanner.
            fichero.close();
            ficheroCopiado.close();
            sc.close();
        } catch (IOException ex) {
            // If there is an error, we will display this message on the console.
            System.out.println("Error al duplicar el fichero.");
        }
    }

    // We create a method to duplicate binary files.
    public void DuplicarFicheroBinario(String nombre){
        // We create the Scanner.
        Scanner sc = new Scanner(System.in);
        // We ask for the name of the new file.
        System.out.println("Dime el noombre para tu nuevo fichero: ");
        // We input the name of the new file via console.
        String nombre2 = sc.nextLine();
        // We use a try-catch for errors.
        try {
            // We read the file we created with the name "hola.jpg".
            FileInputStream fichero = new FileInputStream(nombre);
            // We read all the bytes from the original file and store them in a byte array.
            byte[] datos = fichero.readAllBytes();
            // We close the original file.
            fichero.close();
            // We create the new file with the name we entered via console.
            FileOutputStream ficheroCopiado = new FileOutputStream(nombre2);
            // We write all the bytes to the new file.
            ficheroCopiado.write(datos);
            // We close the files and the Scanner.
            ficheroCopiado.close();
            sc.close();
        } catch (IOException ex) {
            // If there is an error, we will display this message on the console.
            System.out.println("Error al duplicar el fichero.");
        }
    }
}
