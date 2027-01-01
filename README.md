# 🧪 QualityForge – E-Commerce Manual & Automation Testing

**A Software Quality Assurance portfolio project demonstrating Manual Testing and Automation Testing using Java, Selenium WebDriver, TestNG, and Maven.**

QualityForge validates the complete e-commerce shopping journey on the [SauceDemo](https://www.saucedemo.com/) practice application, from user authentication to successful order confirmation. It combines structured manual testing documentation with automated test scripts to demonstrate practical QA skills.

<p align="center">

  <img src="https://img.shields.io/badge/Java-17-orange?logo=openjdk" />
  <img src="https://img.shields.io/badge/Selenium-WebDriver-green?logo=selenium" />
  <img src="https://img.shields.io/badge/TestNG-Testing-red" />
  <img src="https://img.shields.io/badge/Maven-Build%20Tool-blue?logo=apachemaven" />
  <img src="https://img.shields.io/badge/Testing-Manual%20%7C%20Automation-purple" />

</p>

---

## 📌 Project Overview

| Category | Details |
|---|---|
| Application Under Test | SauceDemo |
| Project Type | Manual Testing & Automation Testing |
| Programming Language | Java 17 |
| Automation Framework | Selenium WebDriver |
| Test Framework | TestNG |
| Design Pattern | Page Object Model (POM) |
| Build Tool | Maven |
| Reporting | ExtentReports |
| Browser | Google Chrome |
| Version Control | Git & GitHub |

## 🎯 Project Objectives

- Understand and implement the Software Testing Life Cycle (STLC).
- Design and document structured manual test scenarios and test cases.
- Perform functional testing of e-commerce application features.
- Automate important user workflows using Selenium WebDriver.
- Implement the Page Object Model for maintainable automation scripts.
- Execute test cases using TestNG and manage dependencies using Maven.
- Generate HTML test execution reports using ExtentReports.
- Capture screenshots as testing evidence.

## ✨ Key Features

### 📝 Manual Testing

- Prepared a structured test plan.
- Designed functional test scenarios and detailed test cases.
- Created a reusable bug report template.
- Documented application testing evidence using screenshots.
- Covered product listing, shopping cart, checkout, and order confirmation.

### 🤖 Automation Testing

- Automated valid and invalid user login scenarios.
- Automated product selection and add-to-cart functionality.
- Automated end-to-end checkout workflows.
- Implemented Page Object Model (POM).
- Used TestNG for test execution and organization.
- Integrated ExtentReports for HTML test reporting.
- Used WebDriverManager for browser driver management.

## 📸 Application Screenshots

The following screenshots demonstrate the complete shopping workflow tested in QualityForge.

### A. Login Page

![Login Page](Screenshots/A%20login-page.png)

### B. Products Page

![Products Page](Screenshots/B%20products-page.png)

### C. Shopping Cart

![Shopping Cart](Screenshots/C%20cart-page.png)

### D. Checkout Information

![Checkout Information](Screenshots/D%20checkout-info-page.png)

### E. Checkout Overview

![Checkout Overview](Screenshots/E%20checkout-overview-page.png)

### F. Order Confirmation

![Order Confirmation](Screenshots/F%20order-confirmation.png)

## 🛠️ Technology Stack

| Technology | Purpose |
|---|---|
| Java 17 | Programming language |
| Selenium WebDriver | Browser automation |
| TestNG | Test execution and test management |
| Maven | Build and dependency management |
| WebDriverManager | Browser driver management |
| ExtentReports | HTML test reporting |
| Git & GitHub | Version control and project hosting |

## 🧪 Test Coverage

| Test Scenario | Testing Type |
|---|---|
| Valid User Login | Automation |
| Invalid User Login | Automation |
| Add Product to Cart | Automation |
| Complete Checkout Workflow | Automation |
| Product Listing Verification | Manual |
| Shopping Cart Verification | Manual |
| Checkout Information Validation | Manual |
| Order Confirmation Verification | Manual |

## 🏗️ Project Architecture

QualityForge follows the Page Object Model (POM) design pattern to separate page-specific elements and actions from test scripts.

- **Base:** Handles common test setup and browser initialization.
- **Pages:** Contains page classes and reusable web interactions.
- **Tests:** Contains automated test scenarios.
- **Manual-Testing:** Stores manual test documentation.
- **Screenshots:** Stores application screenshots used as testing evidence.
- **Reports:** Stores generated test execution reports.

## 📂 Project Structure

```text
QualityForge-Ecommerce-Test-Automation/
│
├── Manual-Testing/
│   ├── Test-Plan.md
│   ├── Test-Scenarios.md
│   ├── Test-Cases.csv
│   └── Bug-Report-Template.md
│
├── Screenshots/
│   ├── A login-page.png
│   ├── B products-page.png
│   ├── C cart-page.png
│   ├── D checkout-info-page.png
│   ├── E checkout-overview-page.png
│   └── F order-confirmation.png
│
├── src/
│   └── test/java/com/testpro/
│       ├── base/
│       │   └── BaseTest.java
│       │
│       ├── pages/
│       │   ├── LoginPage.java
│       │   ├── InventoryPage.java
│       │   ├── CartPage.java
│       │   └── CheckoutPage.java
│       │
│       └── tests/
│           ├── LoginTests.java
│           ├── CartTests.java
│           ├── CheckoutTests.java
│           └── OpenWebsite.java
│
├── reports/
├── .gitignore
├── pom.xml
├── testng.xml
└── README.md
```

## ⚙️ Prerequisites

Install the following before running the project:

- Java Development Kit (JDK) 17
- Apache Maven
- Google Chrome
- Visual Studio Code, Eclipse, or another Java IDE

Verify your installations:

```bash
java -version
mvn -version
```

## ▶️ How to Run the Automation Tests

**Step 1: Clone the repository**

```bash
git clone https://github.com/Krithikadp759/qualityforge-ecommerce-test-automation.git
```

**Step 2: Navigate to the project directory**

```bash
cd qualityforge-ecommerce-test-automation
```

**Step 3: Execute the automation test suite**

```bash
mvn clean test
```

Maven downloads the required dependencies and executes the configured TestNG test suite.

Google Chrome launches during browser-based test execution, provided the browser and driver setup are working correctly.

## 📊 Test Reports

QualityForge integrates ExtentReports to generate HTML reports for reviewing test execution results.

After executing the test suite, check the configured report location:

```text
reports/TestPro-Report.html
```

Open the generated HTML report in a browser to review the test execution details.

Failure screenshots are saved in the reports directory when supported by the test implementation.

*Note: Report generation and screenshot availability depend on the current test configuration and execution.*

## 📁 Manual Testing Documentation

The `Manual-Testing` folder contains the following documents:

| Document | Description |
|---|---|
| Test-Plan.md | Testing objectives, scope, and approach |
| Test-Scenarios.md | Functional test scenarios |
| Test-Cases.csv | Detailed test steps and expected results |
| Bug-Report-Template.md | Structured defect reporting format |

## 🔐 Test Credentials

SauceDemo provides public practice credentials:

| Field | Value |
|---|---|
| Application | https://www.saucedemo.com/ |
| Username | `standard_user` |
| Password | `secret_sauce` |

These credentials are intended exclusively for the public SauceDemo practice application.

## 🚀 Future Enhancements

- Data-driven testing using TestNG DataProvider.
- Cross-browser testing with Firefox and Edge.
- CI/CD
