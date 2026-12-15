# AI-Test-Case-Generator-using-Spring-Boot-and-Groq-AI

\<h1 align="center">🧠 AI Test Case Generator\</h1>

\<h3 align="center">Turn Java Code into Intelligent Test Cases with AI 🚀\</h3>

\<p align="center">
&#x20; \<img src="[https://img.shields.io/badge/Java-Backend-orange?style=for-the-badge&logo=openjdk](https://img.shields.io/badge/Java-Backend-orange?style=for-the-badge\&logo=openjdk)" />
&#x20; \<img src="[https://img.shields.io/badge/Spring%20Boot-Framework-6DB33F?style=for-the-badge&logo=springboot](https://img.shields.io/badge/Spring%20Boot-Framework-6DB33F?style=for-the-badge\&logo=springboot)" />
&#x20; \<img src="[https://img.shields.io/badge/Groq-AI-black?style=for-the-badge](https://img.shields.io/badge/Groq-AI-black?style=for-the-badge)" />
&#x20; \<img src="[https://img.shields.io/badge/JUnit-5-25A162?style=for-the-badge&logo=junit5](https://img.shields.io/badge/JUnit-5-25A162?style=for-the-badge\&logo=junit5)" />
&#x20; \<img src="[https://img.shields.io/badge/Maven-Build-C71A36?style=for-the-badge&logo=apachemaven](https://img.shields.io/badge/Maven-Build-C71A36?style=for-the-badge\&logo=apachemaven)" />
\</p>

\<p align="center">
&#x20; \<b>✨ AI-Powered Testing | Edge Case Detection | JUnit 5 Code Generation ✨\</b>
\</p>

---

## 🌟 About the Project

Writing test cases manually can take time. Developers need to think about normal scenarios, boundary conditions, invalid inputs, and unexpected situations before writing reliable tests.

**AI Test Case Generator** is a Spring Boot application integrated with **Groq AI** that helps automate this process.

It accepts Java method code and generates useful test scenarios, identifies possible edge cases, and produces JUnit 5 test code.

The goal is simple:

**Less repetitive test writing. More focus on building reliable software.**

## 🚀 Key Features

| Feature                    | Description                                            |
| -------------------------- | ------------------------------------------------------ |
| 🤖 AI Test Generation      | Generates test scenarios from Java methods.            |
| 🧪 JUnit 5 Code Generation | Produces JUnit 5 test code.                            |
| 🔍 Edge Case Detection     | Identifies unusual and unexpected input conditions.    |
| 📐 Boundary Testing        | Suggests boundary-value test scenarios.                |
| 🛡️ Input Validation       | Validates incoming API requests.                       |
| ⚠️ Exception Handling      | Handles invalid requests and AI service errors.        |
| 🔗 REST API                | Provides test-generation functionality through an API. |

## ⚙️ How It Works

\<p align="center">
&#x20; \<img src="[https://img.shields.io/badge/Step%201-Submit%20Java%20Code-blue?style=flat-square](https://img.shields.io/badge/Step%201-Submit%20Java%20Code-blue?style=flat-square)" />
&#x20; \<img src="[https://img.shields.io/badge/Step%202-AI%20Analysis-purple?style=flat-square](https://img.shields.io/badge/Step%202-AI%20Analysis-purple?style=flat-square)" />
&#x20; \<img src="[https://img.shields.io/badge/Step%203-Generate%20Tests-green?style=flat-square](https://img.shields.io/badge/Step%203-Generate%20Tests-green?style=flat-square)" />
\</p>

```mermaid
flowchart TD
    A["💻 Java Method Input"] --> B["🌱 Spring Boot REST API"]
    B --> C["🤖 Groq AI Integration"]
    C --> D["🔍 Code Analysis"]
    D --> E["📐 Boundary & Edge Case Detection"]
    E --> F["🧪 JUnit 5 Test Generation"]
    F --> G["📦 API Response"]
```

### Example

**Input Java Method**

```java
public int add(int a, int b) {
    return a + b;
}
```

**Possible Test Scenarios**

- Addition of two positive numbers.
- Addition of two negative numbers.
- Addition with zero.
- Addition of positive and negative numbers.
- Integer boundary conditions and overflow considerations.

**Illustrative JUnit 5 Test**

```java
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    @Test
    void testAddition() {
        assertEquals(10, 5 + 5);
    }

    @Test
    void testAdditionWithZero() {
        assertEquals(5, 5 + 0);
    }

    @Test
    void testNegativeNumbers() {
        assertEquals(-10, -5 + -5);
    }
}
```

*The example illustrates the kind of test code the application can generate. Actual output depends on the Java method submitted.*

## 📸 Project Screenshots

See the application in action through these screenshots.

### 1. Successful API Response

\<p align="center">   \<img src="docs/screenshots/postman-response.png" width="90%" alt="Successful Postman API response" /> \</p>

### 2. AI-Generated JUnit 5 Test Cases

\<p align="center">
&#x20; \<img src="docs/screenshots/generated-test-cases.png" width="90%" alt="Generated JUnit 5 test cases" />
\</p>

### 3. Input Validation and Error Handling

\<p align="center">
&#x20; \<img src="docs/screenshots/error-response.png" width="90%" alt="API validation error response" />
\</p>

> 📌 Add your actual screenshots using the filenames shown above. Create the folder `docs/screenshots` in the repository root.

## 🛠️ Technology Stack

\<p align="center">
&#x20; \<img src="[https://skillicons.dev/icons?i=java,spring,maven,git,github,postman](https://skillicons.dev/icons?i=java,spring,maven,git,github,postman)" alt="Technology stack icons" />
\</p>

| Technology   | Purpose                    |
| ------------ | -------------------------- |
| Java         | Backend programming        |
| Spring Boot  | REST API development       |
| Groq AI      | AI-powered test generation |
| JUnit 5      | Unit testing               |
| Maven        | Dependency management      |
| Postman      | API testing                |
| Git & GitHub | Version control            |

## 📥 Getting Started

### Prerequisites

- Java JDK compatible with the project.
- IntelliJ IDEA or another Java IDE.
- Maven.
- Git.
- Postman.
- Groq API key.

### 1. Clone the Repository

```bash
git clone https://github.com/Megha-mahajan27/-AI-Test-Case-Generator-using-Spring-Boot-and-Groq-AI-.git
```

### 2. Open the Project

Open the cloned folder in IntelliJ IDEA and allow Maven to download the dependencies.

### 3. Configure the Groq API Key

1. Visit [Groq Console](https://console.groq.com/).
2. Create an account and generate an API key.
3. Configure the key using the environment variable referenced in your application's configuration.

**Important:** Never commit your actual API key or other secrets to GitHub.

### 4. Build the Application

```bash
mvn clean install
```

### 5. Run the Application

Run the main Spring Boot application class from your IDE.

### 6. Test the API

Open Postman and send a request to the test-generation endpoint using the request method, URL, and JSON structure defined in the project.

## 🧪 Testing and Validation

The project includes testing and validation for:

- JUnit 5 test-code generation.
- Boundary and edge-case scenarios.
- Valid API requests.
- Invalid input handling.
- Exception handling for Groq API failures.
- End-to-end API testing.

## 💡 Why This Project?

This project demonstrates how AI can be integrated into a Java backend application to solve a practical software-development problem.

It brings together:

- Java backend development.
- Spring Boot REST APIs.
- External AI service integration.
- Request validation and exception handling.
- Automated testing concepts.

## 🔮 Future Enhancements

- Automated execution of generated test cases.
- Code coverage analysis.
- Support for additional programming languages.
- GitHub repository integration.
- CI/CD pipeline integration.

## 👩‍💻 Developer

\<h3 align="center">Megha Mahajan\</h3>

\<p align="center">   Java Backend Developer   \<br />   Interested in Java, Spring Boot, Backend Development and AI-powered applications. \</p>

\<p align="center">   \<a href="[https://github.com/Megha-mahajan27](https://github.com/Megha-mahajan27)">     \<img src="[https://img.shields.io/badge/GitHub-Megha--mahajan27-181717?style=for-the-badge&logo=github](https://img.shields.io/badge/GitHub-Megha--mahajan27-181717?style=for-the-badge\&logo=github)" />   \</a> \</p>

---

\<h2 align="center">💜 Thanks for Visiting!\</h2>

\<p align="center">   If you find this project interesting, consider giving it a ⭐ on GitHub. \</p>

\<h3 align="center">🚀 From Java Code to Intelligent Testing!\</h3>


