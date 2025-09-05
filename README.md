# Hands-On Automation (Coding Task)

This project automates testing the **Trendyol** using **Selenium WebDriver**, **Java**, **TestNG**, and **Allure**. It is structured using the **Page Object Model (POM)** and supports parallel test execution, logging, reporting, and retry mechanisms.

---

## 🔧 Technologies & Libraries

| Technology / Library               | Description                                                                 |
|------------------------------------|-----------------------------------------------------------------------------|
| **Java**                           | Used as the main programming language for automation                        |
| **Selenium WebDriver**             | For interacting with web UI elements                                        |
| **TestNG**                         | For organizing, running, and managing test cases (including parallel tests) |
| **Maven**                          | Build automation tool and dependency manager                                |
| **Allure Report**                  | Rich test report generator with step-by-step results                        |
| **SLF4J + Logback**                | For structured and file-based logging                                       |
| **Bonigarcia WebDriverManager**    | Automatically manages browser drivers                                       |
| **Retry Analyzer**                 | Automatically retries failed test cases                                     |
| **POM (Page Object Model)**        | Design pattern for maintainable and reusable test code                      |


---

## 📦 Requirements To Run The Code

Before running the test suite, make sure you have the following installed and configured:

### 1. Java JDK 11+
### 2. Apache Maven 3.8+

# Run all tests using Maven
mvn clean test

# Run tests using a specific TestNG suite file
mvn clean test "-DsuiteXmlFile=src\test\resources\testng.xml"


