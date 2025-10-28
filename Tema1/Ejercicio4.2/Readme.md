# **XML Motorcycle Reader with JAXB**

This program reads and processes an XML file containing motorcycle information using **JAXB (Java Architecture for XML Binding)** in Java.
The XML file (`Motos.xml`) contains multiple motorcycle entries, each with details such as brand, model, year, color, and engine displacement.

The program uses **JAXBContext** and **Unmarshaller** to convert the XML data into Java objects (`Moto` and `Motos` classes).
After reading the XML file, the program displays the motorcycle information on the console and writes it to a text file (`resultadoMotos.txt`).

---

## **Development Ecosystem**

* **Operating System:** Windows
* **IDE:** Visual Studio Code
* **Java Version:** 17.0.10.7

---

## **Program Overview**

### **Classes Used**

* **Main.java**
  Handles the XML reading process using JAXB. It unmarshals the XML into Java objects, prints the information to the console, and writes it to a `.txt` file.
* **Motos.java**
  Represents the root element of the XML file (`<Motos>`). It contains a list of `Moto` objects.
* **Moto.java**
  Represents each motorcycle element (`<Moto>`). It includes fields for brand, model, year, color, and engine displacement. Each field is annotated with `@XmlElement` for XML mapping.

---

## **Instructions to Run the Program**

1. Open the project in your IDE (e.g., Visual Studio Code).
2. Make sure the file `Motos.xml` is located in the project root directory.
3. Run the `Main.java` class.
4. The program will:
   * Parse the XML file using JAXB.
   * Display the motorcycle data in the console.
   * Write the same information to a text file named `resultadoMotos.txt`.

---

## **File Download Instructions**

1. Click the **Download** button.
2. Select the **ZIP file** option.
3. Download and save it to your preferred folder.
4. Unzip the file.
5. Open the project in your IDE and run `Main.java`.
