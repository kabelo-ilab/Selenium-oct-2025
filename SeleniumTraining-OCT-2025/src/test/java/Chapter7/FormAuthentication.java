package Chapter7;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.awt.*;
import java.io.File;
import java.io.IOException;

import static org.testng.Assert.*;

/**
 * Created by @author Kabelo Tlhape
 * Created on: 10/29/2025
 * FormAuthentication:
 */
public class FormAuthentication {
    WebDriver driver;
    ExtentReports report;
    ExtentSparkReporter rptSpark;
    String reportURI = "src/test/resources/Reports/Form Authentication.html";
    String errorMsg = "";
    @BeforeClass
    void setup(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        report = new ExtentReports();
        rptSpark = new ExtentSparkReporter(reportURI);

        rptSpark.config().setReportName("Form Authentication");
        rptSpark.config().setDocumentTitle("Login Test");

        report.attachReporter(rptSpark);
    }

    @Test(testName = "TC1" , description = "Landing Page", priority = 1)
    void openLandingPage(){
        String expectedText = "Welcome to the-internet";
        driver.get("https://the-internet.herokuapp.com/");

        WebElement lblHeading = driver.findElement(By.cssSelector(".heading"));

        String actualText = lblHeading.getText();

        errorMsg = "The heading should read as: " + expectedText;
        assertEquals(actualText, expectedText, errorMsg);

    }
    @Test(testName = "TC2" , description = "Open Login Page", priority = 2)
    void openLoginPage(){
        driver.findElement(By.cssSelector("a[href='/login']")).click();
        String expectedURL = "https://the-internet.herokuapp.com/login";
        String actualURL = driver.getCurrentUrl();

        errorMsg = "The current URL should be: " + expectedURL;
        assertEquals(expectedURL, actualURL, errorMsg);
    }

    @Test(testName = "TC3" , description = "Verify Successful Login", priority = 3)
    void verifySuccessfulLogin(){

        driver.findElement(By.cssSelector("#username")).sendKeys("tomsmith");
        driver.findElement(By.cssSelector("#password")).sendKeys("SuperSecretPassword!");
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        WebElement btnLogout = driver.findElement(By.cssSelector("a[href='/logout']"));

        errorMsg = "Button 'Logout' should be displayed";

        assertTrue(btnLogout.isDisplayed(), errorMsg);

    }

    @AfterMethod
    void createReport(ITestResult result){
        ExtentTest myTest = report.createTest(result.getMethod().getDescription());
        //take screenshot
        String screenShot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);

        Status testStatus = Status.FAIL;

        if (result.getStatus() == ITestResult.SUCCESS){
            testStatus = Status.PASS;
            errorMsg = result.getMethod().getDescription() + " has passed";
        }

        myTest.log(testStatus, errorMsg);
        //attach screenshot to the test
        myTest.addScreenCaptureFromBase64String(screenShot);
    }

    @AfterClass(description = "Close all resources")
    void finish(){
        report.flush();
        try {
            Desktop.getDesktop().browse(new File(reportURI).toURI());
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
    }
}
