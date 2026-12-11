package com.testpro.base;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.*;
import java.io.File;
import java.nio.file.*;
import java.time.Duration;

public class BaseTest {
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected static ExtentReports extent;
    protected ExtentTest reportTest;

    @BeforeSuite
    public void startReport() {
        new File("reports").mkdirs();
        ExtentSparkReporter spark = new ExtentSparkReporter("reports/TestPro-Report.html");
        extent = new ExtentReports();
        extent.attachReporter(spark);
        extent.setSystemInfo("Project", "TestPro - SauceDemo QA");
        extent.setSystemInfo("Framework", "Selenium + TestNG + Java");
    }

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://www.saucedemo.com/");
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if (reportTest != null) {
            if (result.getStatus() == ITestResult.SUCCESS) reportTest.pass("Test passed");
            else {
                reportTest.fail("Test failed: " + result.getThrowable());
                takeScreenshot(result.getName());
            }
        }
        if (driver != null) driver.quit();
    }

    protected void takeScreenshot(String testName) {
        try {
            File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(source.toPath(), Path.of("reports", testName + ".png"),
                    StandardCopyOption.REPLACE_EXISTING);
        } catch (Exception e) {
            System.err.println("Screenshot could not be saved: " + e.getMessage());
        }
    }

    @AfterSuite
    public void flushReport() {
        if (extent != null) extent.flush();
    }
}
