# Selenium Final Project

## Project Overview
This project is an automated testing project using Selenium WebDriver, Java, JUnit 5, and Maven.

The project tests the Login and File Upload functionalities of the Expand Testing website.

## Technologies Used
- Java
- Selenium WebDriver 4.55.0
- JUnit 5
- Maven
- Eclipse IDE
- Google Chrome

## Website Under Test
https://practice.expandtesting.com/

## Test Cases

### Login Tests
1. **Valid Login:** Verify login with correct username and password.
2. **Invalid Username:** Verify login with an incorrect username.
3. **Invalid Password:** Verify login with an incorrect password.

### File Upload Tests
4. **Valid File Upload:** Verify uploading a valid file.
5. **Upload Without File:** Verify the behavior when submitting without selecting a file.
6. **Verify File Name:** Verify that the uploaded file name is displayed correctly.

## Test Credentials
- Username: `practice`
- Password: `SuperSecretPassword!`

## How to Run
1. Clone the repository.
2. Open the project in Eclipse as a Maven project.
3. Update Maven dependencies.
4. Run the tests using:

```bash
mvn test
```

## Project Structure

```text
SeleniumFinalProject
│
├── src
│   └── test
│       └── java
│           └── tests
│               ├── LoginTest.java
│               ├── FileUploadTest.java
│               └── AllTests.java
│
├── pom.xml
├── .gitignore
└── README.md
```

## Author
Selenium Automation Testing Project
