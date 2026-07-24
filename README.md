# Currency Exchange Rate Processor

## Overview

This project develops a Java application capable of reading a file containing historical currency exchange rates, calculating the average exchange rate, and performing currency conversions between **British Pounds (£)** and **US Dollars ($)**.

The solution is divided into separate classes that demonstrate the principles of object-oriented programming by separating file reading, data processing and testing into distinct responsibilities. Exchange-rate data is read from an external text file, converted into numerical values, averaged, and then used to perform currency conversions.

---

## Features

- Reads exchange-rate data from an external text file.
- Converts text-based exchange rates into numerical values.
- Calculates the average exchange rate.
- Converts Pounds (£) to Dollars ($).
- Converts Dollars ($) to Pounds (£).
- Stores processed exchange-rate data within an object.
- Includes a custom test program to independently verify all functionality.

---

## Technologies Used

- Java
- Eclipse IDE

---

## Project Structure

| File | Description |
|------|-------------|
| ERFReader.java | Reads the exchange-rate file and returns its contents as a String. |
| ERDataProcessor.java | Processes exchange-rate data, calculates the average exchange rate and performs currency conversions. |
| ERDataProcessorTest.java | Personal test program created to verify and demonstrate the functionality of the project. |
| example.cf | Sample exchange-rate data used by the application. |

---

## How the Program Works

The program processes exchange-rate data in several stages:

1. Reads the contents of the exchange-rate file.
2. Splits the text into individual exchange-rate values.
3. Converts each value from a `String` into a `double`.
4. Stores the values in an array.
5. Calculates the average exchange rate.
6. Uses the average rate to convert between Pounds and Dollars.
7. Displays the processed data and conversion results.

### Example

**Exchange Rate File**

```text
1.29
1.31
1.30
1.29
1.30
1.30
1.31
1.27
1.28
1.27
1.25
1.29
```

**Calculated Average**

```text
1.288333333333333
```

**Example Conversion**

```text
£100.00 → $128.83
$100.00 → £77.62
```

---

## Object-Oriented Design

The application is organised into separate classes, each with a single responsibility.

| Class | Responsibility |
|-------|----------------|
| `ERFReader` | Reads exchange-rate data from a file. |
| `ERDataProcessor` | Processes exchange-rate data and performs currency conversions. |
| `ERDataProcessorTest` | Tests and demonstrates the functionality of the application. |

This separation of responsibilities makes the code easier to understand, maintain and extend.

---

## Testing

The project includes a custom test program that verifies each stage of the application.

The tests demonstrate that:

- The exchange-rate file is successfully read.
- Exchange-rate data is correctly processed.
- The average exchange rate is calculated accurately.
- Pound-to-Dollar conversion produces the expected result.
- Dollar-to-Pound conversion produces the expected result.
- Getter methods correctly return the stored exchange-rate data.

The custom test program was written independently from the original coursework helper file to demonstrate testing and verification skills.

---

## Skills Demonstrated

This project demonstrates practical experience with:

- Java programming
- Object-Oriented Programming (OOP)
- Classes and objects
- Encapsulation
- Arrays
- String manipulation
- File handling
- Mathematical calculations
- Data processing
- Method design
- Testing and debugging
- Code documentation and commenting

---

## Learning Outcomes

Through completing this project I developed a stronger understanding of:

- Designing applications using multiple classes with clearly defined responsibilities.
- Reading and processing data from external files.
- Converting textual data into numerical data for calculations.
- Working with arrays to store and process collections of values.
- Applying object-oriented programming principles to solve programming problems.
- Creating reusable methods and objects.
- Writing independent test programs to verify application behaviour.
- Producing readable, maintainable and well-documented Java code.

---

## Author

**Sean Dixon**
