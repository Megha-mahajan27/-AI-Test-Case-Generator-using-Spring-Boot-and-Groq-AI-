# 🚀 AI-Test-Case-Generator-using-Spring-Boot-and-Groq-AI

<p align="center">
  <img src="https://img.shields.io/badge/Java-Backend-orange?style=for-the-badge&logo=openjdk" />
  <img src="https://img.shields.io/badge/Spring_Boot-Framework-6DB33F?style=for-the-badge&logo=springboot" />
  <img src="https://img.shields.io/badge/Groq-AI-black?style=for-the-badge" />
  <img src="https://img.shields.io/badge/JUnit-5-25A162?style=for-the-badge&logo=junit5" />
  <img src="https://img.shields.io/badge/Maven-Build-C71A36?style=for-the-badge&logo=apachemaven" />
</p>

<p align="center">
  <b>💡 Transform Java Code into Intelligent Test Cases with AI!</b>
</p>

---

## 🌟 About the Project

Writing test cases manually can be time-consuming. Developers need to consider normal scenarios, boundary conditions, invalid inputs, and unexpected situations.

**AI Test Case Generator** is an AI-powered backend application built using Spring Boot and Groq AI.

It accepts Java method code and generates:

- 🤖 Automated test scenarios
- 🔍 Edge cases
- 📐 Boundary test scenarios
- 🧪 JUnit 5 test code

**The goal:** Reduce repetitive testing work and help developers think about more test scenarios.

---

## 🚀 Key Features

| Feature | Description |
|---|---|
| 🤖 AI Test Generation | Generates test scenarios from Java methods |
| 🧪 JUnit 5 Generation | Produces JUnit 5 test code |
| 🔍 Edge Case Detection | Identifies unusual input conditions |
| 📐 Boundary Testing | Suggests boundary-value scenarios |
| 🛡️ Input Validation | Validates incoming API requests |
| ⚠️ Exception Handling | Handles invalid requests and AI service errors |
| 🔗 REST API | Exposes test-generation functionality |

---

## ⚙️ How It Works

```mermaid
flowchart TD
    A["💻 Java Method Input"] --> B["🌱 Spring Boot REST API"]
    B --> C["🤖 Groq AI Integration"]
    C --> D["🔍 Code Analysis"]
    D --> E["📐 Edge Case Detection"]
    E --> F["🧪 JUnit 5 Test Generation"]
    F --> G["📦 API Response"]
```

---

## 💻 Example

### Input Java Method

```java
public int add(int a, int b) {
    return a + b;
}
```

### Possible Test Scenarios

- Addition of two positive numbers.
- Addition of two negative numbers.
- Addition with zero.
- Addition of positive and negative numbers.
- Boundary and overflow considerations.

### Illustrative JUnit 5 Test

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

*This is an illustrative example of the kind of test code the application can generate.*

---

## 📸 Project Screenshots

### 1. Successful API Response

![Successful API Response](docs/screenshots/postman-response.png)

### 2. AI-Generated JUnit 5 Test Cases

![Generated JUnit Test Cases](docs/screenshots/generated-test-cases.png)

### 3. Input Validation and Error Handling

![Error Response](docs/screenshots/error-response.png)

> Add your actual Postman screenshots in the `docs/screenshots` folder using the filenames above.

---

## 🛠️ Technology Stack

<p align="center">
  <img src="https://skillicons.dev/icons?i=java,spring,maven,git,github,postman" />
</p>

| Technology | Purpose |
|---|---|
| Java | Backend programming |
| Spring Boot | REST API development |
| Groq AI | AI-powered test generation |
| JUnit 5 | Unit testing |
| Maven | Dependency management |
| Postman | API testing |
| Git & GitHub | Version control |

---

## 📥 Getting Started

### Prerequisites

- Java JDK compatible with the project
- IntelliJ IDEA or another Java IDE
- Maven
- Git
- Postman
- Groq API key

### 1. Clone the Repository

```bash
git clone https://github.com/Megha-mahajan27/-AI-Test-Case-Generator-using-Spring-Boot-and-Groq-AI-.git
```

### 2. Open the Project

Open the cloned project in IntelliJ IDEA and allow Maven to download the dependencies.

### 3. Configure Groq API

1. Visit [Groq Console](https://console.groq.com/).
2. Generate your API key.
3. Configure it using the environment variable referenced in your application configuration.

**Security:** Never upload your actual API key to GitHub.

### 4. Build the Application

```bash
mvn clean install
```

### 5. Run the Application

Run the main Spring Boot application class from your IDE.

### 6. Test with Postman

Send a request to the test-generation endpoint using the request method, URL, and JSON structure defined in the project.

---

## 🧪 Testing and Validation

The project includes testing and validation for:

- JUnit 5 test-code generation.
- Boundary and edge-case scenarios.
- Valid API requests.
- Invalid input handling.
- Exception handling for Groq API failures.
- End-to-end API testing.

---

## 💡 Why This Project?

This project demonstrates the integration of Artificial Intelligence with Java backend development.

It brings together:

- Java programming
- Spring Boot REST APIs
- External AI integration
- Request validation
- Exception handling
- Automated testing concepts

---

## 🔮 Future Enhancements

- Automated execution of generated test cases.
- Code coverage analysis.
- Support for additional programming languages.
- GitHub repository integration.
- CI/CD pipeline integration.

---

## ----By-----

### Megha Mahajan

Interested in Java, Spring Boot, backend development, and AI-powered applications.

[![GitHub](https://img.shields.io/badge/GitHub-Megha--mahajan27-181717?style=for-the-badge&logo=github)](https://github.com/Megha-mahajan27)

---

## 💜 Thanks for Visiting!

If you find this project interesting, consider giving it a ⭐ on GitHub.

**🚀 From Java Code to Intelligent Testing!**
