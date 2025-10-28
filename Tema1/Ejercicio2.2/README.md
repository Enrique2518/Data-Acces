# **XML Car Reader**

This Java program reads an XML file containing information about cars and processes it using the DOM (Document Object Model) parser. It extracts details such as brand, model, year of manufacture, power, and type for each car listed in the XML file.

The program uses Java’s built-in `DocumentBuilderFactory` and `DocumentBuilder` to parse the XML file and traverse its structure. It then prints the content of each `<coche>` node to the console in a formatted way.

## Development Ecosystem

- **Operating System:** Windows
- **IDE:** Visual Studio Code
- **Java Version:** 17.0.10.7

## Instructions for Using the Program

1. Open the project in your IDE.
2. Make sure the `Coches.xml` file is placed in the root directory of your project or correctly referenced in your code.
3. Run the `Main` class.
4. If the file is found and correctly formatted, the program will display the message `Fichero XML abierto correctamente` and print the information of each car:
   - Marca (Brand)
   - Modelo (Model)
   - Año de fabricación (Year of manufacture)
   - Potencia (Power)
   - Tipo (Type)
5. If the file is not found or an error occurs during parsing, you will see an error message in the console.
