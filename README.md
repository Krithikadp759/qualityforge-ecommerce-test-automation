# QualityForge – E-Commerce Manual & Automation Testing

A QA portfolio project demonstrating **Manual Testing and Automation Testing** of an e-commerce application using Java, Selenium WebDriver, TestNG and Maven.

The project covers the core shopping journey, from user login to successful checkout, with documented manual test scenarios and automated test execution.

## Project Overview

**Application Under Test:** [SauceDemo](https://www.saucedemo.com/)

**Project Type:** Manual Testing + Automation Testing

**Framework:** Selenium WebDriver + TestNG + Page Object Model

**Language:** Java 17

## Key Features

- Designed manual test scenarios and test cases.
- Created a manual test plan and bug report template.
- Automated valid and invalid login scenarios.
- Automated add-to-cart functionality.
- Automated checkout workflow.
- Implemented Page Object Model (POM).
- Integrated ExtentReports for HTML test reporting.
- Captured screenshots as evidence of manual testing.

## Tech Stack

| Technology | Purpose |
|---|---|
| Java 17 | Programming language |
| Selenium WebDriver | Browser automation |
| TestNG | Test execution and test management |
| Maven | Build and dependency management |
| WebDriverManager | ChromeDriver management |
| ExtentReports | HTML test reporting |
| Git & GitHub | Version control and project hosting |

## Application Screenshots

### 1. Login Page
![Login Page](Screenshots/login-page.png)

### 2. Products Page
![Products Page](Screenshots/products-page.png)

### 3. Shopping Cart
![Shopping Cart](Screenshots/cart-page.png)

### 4. Checkout Information
![Checkout Information](Screenshots/checkout-info-page.png)

### 5. Checkout Overview
![Checkout Overview](Screenshots/checkout-overview-page.png)

### 6. Order Confirmation
![Order Confirmation](Screenshots/order-confirmation.png)

## Test Coverage

| Test Scenario | Testing Type |
|---|---|
| Valid User Login | Automation |
| Invalid User Login | Automation |
| Add Product to Cart | Automation |
| Complete Checkout | Automation |
| Product Listing Verification | Manual |
| Shopping Cart Verification | Manual |
| Checkout Information Validation | Manual |
| Order Confirmation Verification | Manual |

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
│   ├── login-page.png
│   ├── products-page.png
│   ├── cart-page.png
│   ├── checkout-info-page.png
│   ├── checkout-overview-page.png
│   └── order-confirmation.png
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

## Prerequisites

Install the following before running the project:

1. Java Development Kit (JDK) 17.
2. Apache Maven.
3. Google Chrome.
4. Visual Studio Code or another Java IDE.

Verify the installations:

```bash
java -version
mvn -version
```

## How to Run the Automation Tests

**Step 1:** Clone the repository.

```bash
git clone https://github.com/Krithikadp759/qualityforge-ecommerce-test-automation.git
```

**Step 2:** Open the project directory.

```bash
cd qualityforge-ecommerce-test-automation
```

**Step 3:** Execute the automation test suite.

```bash
mvn clean test
```

Maven downloads the required dependencies and executes the TestNG test suite.

Chrome opens automatically during execution.

## Test Reports

After test execution, check the generated HTML report:

```text
reports/TestPro-Report.html
```

Open the HTML file in a browser to review the test execution results.

Failure screenshots are saved in the reports folder when supported by the test implementation.

## Manual Testing Documents

The `Manual-Testing` folder contains:

- **Test Plan:** Testing objectives, scope and approach.
- **Test Scenarios:** Scenarios covering application functionality.
- **Test Cases:** Documented test steps and expected results.
- **Bug Report Template:** Format for reporting reproducible defects.

## Test Credentials

For the public SauceDemo practice application:

```text
Username: standard_user
Password: secret_sauce
```

These are public demo credentials and must only be used on the practice website.

## Future Enhancements

- Data-driven testing using TestNG DataProvider.
- Cross-browser testing with Firefox and Edge.
- CI/CD integration using GitHub Actions.
- API testing using REST Assured.
- Accessibility testing.

## Author

**Krithika D P**

GitHub: [Krithikadp759](https://github.com/Krithikadp759)

Project Repository: [QualityForge – E-Commerce Test Automation](https://github.com/Krithikadp759/qualityforge-ecommerce-test-automation)

---

*This project was developed for learning and portfolio demonstration. Test results depend on the availability and current behaviour of the public demo application.*