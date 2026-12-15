# 🚀 AI Test Case Generator using Spring Boot & Groq AI

<p align="center">
  <img src="https://img.shields.io/badge/Java-Backend-orange?style=for-the-badge&logo=openjdk" />
  <img src="https://img.shields.io/badge/Spring%20Boot-Framework-6DB33F?style=for-the-badge&logo=springboot" />
  <img src="https://img.shields.io/badge/Groq-AI%20Powered-black?style=for-the-badge" />
  <img src="https://img.shields.io/badge/JUnit-5-25A162?style=for-the-badge&logo=junit5" />
  <img src="https://img.shields.io/badge/Maven-Build-C71A36?style=for-the-badge&logo=apachemaven" />
</p>

<p align="center">
  <b>✨ Automate Testing | Discover Edge Cases | Generate JUnit 5 Code ✨</b>
</p>

---

## 🌟 About The Project

**AI Test Case Generator** is an AI-powered backend application developed using Java, Spring Boot, and Groq AI.

It accepts Java methods as input and automatically generates test scenarios, identifies boundary conditions, detects edge cases, and suggests JUnit 5 test code.

🎯 The main goal is to reduce manual testing effort and improve software testing productivity.

---

## 💡 Key Features

- 🤖 **AI-Based Test Generation** – Generates test scenarios using Groq AI.
- 🧪 **JUnit 5 Code Generation** – Automatically suggests JUnit 5 test code.
- 🔍 **Edge Case Detection** – Identifies unusual and unexpected input conditions.
- 📊 **Boundary Testing** – Suggests boundary value test scenarios.
- ⚡ **REST API Integration** – Provides endpoints for test generation.
- 🛡️ **Exception Handling** – Handles invalid requests and API errors.
- ✅ **Input Validation** – Validates incoming request data.
- 📦 **Structured Responses** – Returns organized AI-generated results.

---

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| ☕ Java | Backend programming |
| 🌱 Spring Boot | REST API development |
| 🤖 Groq AI | AI test generation |
| 🧪 JUnit 5 | Unit testing |
| 📦 Maven | Dependency management |
| 🚀 Postman | API testing |
| 🐙 Git & GitHub | Version control |

---

## ⚙️ How It Works

```text
       Java Method
            |
            v
      REST API Request
            |
            v
      Spring Boot Backend
            |
            v
         Groq AI
            |
            v
    Test Scenario Generation
            |
            v
     Boundary & Edge Cases
            |
            v
     JUnit 5 Test Code
            |
            v
       API Response
```

---

## 💻 Example

### Input Java Method

```java
public int add(int a, int b) {
    return a + b;
}
```

### AI-Generated Test Scenarios

- Positive number addition
- Negative number addition
- Addition with zero
- Mixed positive and negative numbers
- Integer boundary values

### Generated JUnit 5 Example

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

---

## 📸 Screenshots

### 1. API Testing – Postman

_Add your actual successful Postman response screenshot here._

<!-- Add screenshot: docs/screenshots/postman-response.png -->

### 2. AI-Generated JUnit 5 Test Cases

_Add your actual generated test case screenshot here._

<!-- Add screenshot: docs/screenshots/generated-test-cases.png -->

---

## 📥 Installation & Setup

### Prerequisites

Install the following software:

- Java JDK (compatible with the project's configured Java version)
- IntelliJ IDEA or Eclipse
- Git
- Postman
- Groq API Key

### Step 1: Clone Repository

```bash
git clone https://github.com/Megha-mahajan27/-AI-Test-Case-Generator-using-Spring-Boot-and-Groq-AI-.git
```

### Step 2: Open Project

Open the downloaded project folder in IntelliJ IDEA.

Wait for Maven to download all required dependencies.

### Step 3: Configure Groq API Key

1. Visit https://console.groq.com/
2. Create an account.
3. Generate your API key.
4. Configure the environment variable expected by the application.

**Important:** Never share or upload your secret API key to GitHub.

### Step 4: Run Application

Run the Spring Boot main application class from IntelliJ IDEA.

### Step 5: Test Using Postman

Open Postman and send a request to the application's test generation endpoint using the request body defined by the project.

---

## 🎯 Use Cases

- 👨‍💻 Helps developers generate unit test scenarios.
- 🧪 Reduces manual test case writing.
- 🔍 Helps identify boundary conditions.
- 📚 Useful for learning JUnit 5 testing.
- ⚡ Improves testing workflow productivity.

---

## 🔮 Future Enhancements

- Automated execution of generated test cases.
- Code coverage analysis.
- Support for multiple programming languages.
- GitHub repository integration.
- Test case quality evaluation.
- CI/CD pipeline integration.

---

## 👩‍💻 Developer

**Megha Mahajan**

Java Backend Developer

🐙 GitHub: [Megha-mahajan27](https://github.com/Megha-mahajan27)

---

## ⭐ Support

If you find this project interesting, give this repository a ⭐ on GitHub!

<p align="center">
  <b>🚀 Built with Java, Spring Boot and Groq AI</b>
</p>
