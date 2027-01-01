# QualityForge – E-Commerce Manual & Automation Testing

A comprehensive **Software Quality Assurance (QA) portfolio project** demonstrating Manual Testing and Automation Testing of an e-commerce application using **Java, Selenium WebDriver, TestNG, and Maven**.

QualityForge focuses on validating the complete e-commerce shopping journey, from user authentication to successful order confirmation, through structured manual test documentation and automated test execution.

---

## Project Overview

| Category | Details |
|---|---|
| Application Under Test | [SauceDemo](https://www.saucedemo.com/) |
| Project Type | Manual Testing & Automation Testing |
| Programming Language | Java 17 |
| Automation Framework | Selenium WebDriver |
| Test Framework | TestNG |
| Design Pattern | Page Object Model (POM) |
| Build Tool | Maven |
| Reporting | ExtentReports |
| Version Control | Git & GitHub |

## Key Features

- Designed and documented manual test scenarios and test cases.
- Prepared test plans and bug report templates.
- Automated valid and invalid user login scenarios.
- Automated product selection and add-to-cart functionality.
- Automated end-to-end checkout workflows.
- Implemented Page Object Model (POM) for maintainable automation scripts.
- Integrated ExtentReports for HTML test execution reports.
- Captured application screenshots as manual testing evidence.

---

## Application Screenshots

The following screenshots demonstrate the application's complete shopping workflow.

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

---

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 17 | Programming language |
| Selenium WebDriver | Browser automation |
| TestNG | Test execution and test management |
| Maven | Build and dependency management |
| WebDriverManager | Browser driver management |
| ExtentReports | HTML test reporting |
| Git & GitHub | Version control and repository management |

---

## Test Coverage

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

---

## Project Structure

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
│       ├── pages/
│       │   ├── LoginPage.java
│       │   ├── InventoryPage.java
│       │   ├── CartPage.java
│       │   └── CheckoutPage.java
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

---

## Prerequisites

Install the following:

1. Java Development Kit (JDK) 17
2. Apache Maven
3. Google Chrome
4. Visual Studio Code, Eclipse, or another Java IDE

Verify the installations:

```bash
java -version
mvn -version
```

---

## How to Run the Automation Tests

### Step 1: Clone the repository

```bash
git clone https://github.com/Krithikadp759/qualityforge-ecommerce-test-automation.git
```

### Step 2: Navigate to the project directory

```bash
cd qualityforge-ecommerce-test-automation
```

### Step 3: Execute the automation test suite

```bash
mvn clean test
```

Maven downloads the required dependencies and executes the TestNG test suite.

Google Chrome launches automatically during browser-based test execution, provided the browser and driver setup are working correctly.

---

## Test Reports

After test execution, check the generated HTML report:

```text
reports/TestPro-Report.html
```

Open the HTML report in a browser to review test execution results.

Failure screenshots are saved in the reports directory when supported by the test implementation.

---

## Manual Testing Documentation

The `Manual-Testing` folder contains:

| Document | Description |
|---|---|
| Test-Plan.md | Testing objectives, scope, and approach |
| Test-Scenarios.md | Functional test scenarios |
| Test-Cases.csv | Detailed test steps and expected results |
| Bug-Report-Template.md | Structured defect reporting format |

---

## Test Credentials

SauceDemo public practice application credentials:

```text
Username: standard_user
Password: secret_sauce
```

These credentials are intended exclusively for the public SauceDemo practice application.

---

## Future Enhancements

- Data-driven testing using TestNG DataProvider.
- Cross-browser testing with Firefox and Edge.
- CI/CD integration using GitHub Actions.
- API testing using REST Assured.
- Accessibility testing.

---

## Author

**Krithika D P**

- **GitHub:** [Krithikadp759](https://github.com/Krithikadp759)
- **LinkedIn:** [Krithika D P](https://www.linkedin.com/in/krithika-d-p-850123257/)
- **Portfolio:** [Krithika AI Soul](https://krithika-ai-soul.lovable.app/)

**Project Repository:** [QualityForge – E-Commerce Manual & Automation Testing](https://github.com/Krithikadp759/qualityforge-ecommerce-test-automation)

---

*This project was developed for learning and portfolio demonstration. Test execution results depend on the availability and current behaviour of the public demo application.*