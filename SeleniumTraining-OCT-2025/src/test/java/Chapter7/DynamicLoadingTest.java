package Chapter7;

import com.aventstack.extentreports.Status;
import com.google.common.io.Files;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;

import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;

import static org.testng.Assert.*;

/**
 * Created by @author Kabelo Tlhape
 * Created on: 10/29/2025
 * DynamicLoadingTest:
 */
public class DynamicLoadingTest {

    WebDriver driver;
    @BeforeClass
    public void setup(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test(testName = "TC1 - Open landing page", description = "TC1 - Open landing page", priority = 1)
    void openLandingPage(){
        String expectedText = "Welcome to the-internet";
        driver.get("https://the-internet.herokuapp.com/");

        WebElement lblHeading = driver.findElement(By.cssSelector(".heading"));

        String actualText = lblHeading.getText();

        assertEquals(actualText, expectedText);
    }

    @Test(testName = "TC2 - Open dynamic loading page",description = "TC2 - Open dynamic loading page", priority = 2)
    void openDynamicLoadingPage(){
        driver.findElement(By.cssSelector("a[href='/dynamic_loading']")).click();

        WebElement lblHeading = driver.findElement(By.cssSelector("div[class='example'] h3"));

        assertTrue(lblHeading.getText().contains("Dynamically Loaded Page Elements"));
    }

    @Test(testName = "TC3 - Hidden Elements", description = "TC3 - Hidden Elements", priority = 3)
    void openHiddenElementsPage(){
        driver.findElement(By.cssSelector("a[href='/dynamic_loading/1']")).click();

        WebElement btnStart = driver.findElement(By.cssSelector("div[id='start'] button"));

        assertTrue(btnStart.isDisplayed());
    }

    @AfterMethod
    void captureScreenShot(ITestResult result){

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(Calendar.getInstance().getTime());
        try {
            //Take a screenshot
            File sourceFile = ((TakesScreenshot) (driver))
                    .getScreenshotAs(OutputType.FILE);

            //TC3 - Hidden Elements_20251029_090425.png
            String imageName = result.getMethod().getDescription() + "_" + timeStamp + ".png";
            File destinationFile = new File("src/test/resources/Images/" + imageName);
            //move the source file from memory to physical location
            Files.move(sourceFile, destinationFile);
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }


    }

}
