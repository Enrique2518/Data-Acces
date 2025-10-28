# **XML Motorcycle Parser**

This program reads and processes an XML file containing motorcycle information using the **SAX (Simple API for XML)** parsing method in Java.
The XML file (`Motos.xml`) contains multiple motorcycle entries, each with details such as brand, model, year, color, and engine displacement.

The program uses a **SAXParserFactory** to create a **SAXParser** that reads the XML file and delegates the parsing logic to a custom handler class (`LibroHandler`).
This handler manages SAX events and extracts the information of each motorcycle as the XML file is processed.


## **Development Ecosystem**

* **Operating System:** Windows
* **IDE:** Visual Studio Code
* **Java Version:** 17.0.10.7


## **Instructions to Run the Program**

1. Open the project in your IDE (e.g., Visual Studio Code).
2. Make sure the file `Motos.xml` is located in the project root directory.
3. Run the `Main.java` class.
4. The program will parse the XML file and display the extracted information in the console.


## **File Download Instructions**

1. Click the **Download** button.
2. Select the **ZIP file** option.
3. Download and save it to your preferred folder.
4. Unzip the file.
5. Open it in your IDE and run `Main.java`.
