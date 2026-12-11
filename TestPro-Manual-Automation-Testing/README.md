# TestPro – Manual & Automation Testing Portfolio

A QA portfolio project that tests the core shopping journey on the public SauceDemo practice website using **manual testing** and **Selenium automation**.

## Project highlights
- Manual test plan, 20 test scenarios, sample test cases and a defect-report template.
- Selenium WebDriver + Java + TestNG + Maven automation framework.
- Page Object Model (POM) for maintainable test code.
- Automated checks for valid login, invalid login, adding an item to cart and completing checkout.
- ExtentReports HTML report and failure screenshots.

## Application under test
https://www.saucedemo.com/

Practice credentials:
- Username: `standard_user`
- Password: `secret_sauce`

Use only the public demo application and its published practice credentials.

## Tech stack
Java 17 · Selenium 4 · TestNG · Maven · WebDriverManager · ExtentReports · Git/GitHub

## Project structure
```text
TestPro-Manual-Automation-Testing/
├── Manual-Testing/
│   ├── Test-Plan.md
│   ├── Test-Scenarios.md
│   ├── Test-Cases.csv
│   └── Bug-Report-Template.md
├── src/test/java/com/testpro/
│   ├── base/BaseTest.java
│   ├── pages/
│   │   ├── LoginPage.java
│   │   ├── InventoryPage.java
│   │   ├── CartPage.java
│   │   └── CheckoutPage.java
│   └── tests/
│       ├── LoginTests.java
│       ├── CartTests.java
│       └── CheckoutTests.java
├── pom.xml
└── testng.xml
```

## Prerequisites
1. Install JDK 17 and configure `JAVA_HOME`.
2. Install Apache Maven.
3. Install Google Chrome.
4. Verify with `java -version` and `mvn -version`.

## Run automation tests
Open a terminal in the project root and run:
```bash
mvn clean test
```
WebDriverManager downloads/configures the compatible ChromeDriver. The tests open Chrome and use the public demo site.

## View report
After the run, open:
`reports/TestPro-Report.html`

Failure screenshots are saved in the `reports/` folder when a test fails.

## Manual testing workflow
1. Read `Manual-Testing/Test-Plan.md`.
2. Execute the scenarios in `Manual-Testing/Test-Scenarios.md`.
3. Record actual results and status in `Manual-Testing/Test-Cases.csv`.
4. Log any reproducible defects using `Manual-Testing/Bug-Report-Template.md`.
5. Add genuine screenshots and an execution summary after testing.

## Notes
- This is a learning/portfolio project, not a claim that every possible scenario has been tested.
- Test results depend on the current state and availability of the demo website.
- Update locators if the demo website UI changes.
- Do not report sample or unverified defects as real bugs.

## Future improvements
- Add data-driven tests with TestNG DataProvider.
- Add cross-browser execution for Firefox and Edge.
- Add CI execution with GitHub Actions.
- Add API testing and accessibility checks.

## Author
Add your name, GitHub profile link and contact details here.
