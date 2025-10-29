package Chapter6;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.time.Duration;

import static org.testng.Assert.*;

/**
 * Created by @author Kabelo Tlhape
 * Created on: 10/28/2025
 * HRMLogin:
 */
public class HRMLoginTest {

    WebDriver driver;
    @BeforeClass
    public void setup(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test(testName = "Reset")
    public void resetCookies(){
        driver.manage().deleteAllCookies();
    }


    @Test(testName = "TC1 - Valid Login", dataProvider = "validCredentials", priority = 1)
    public void testValidLogin(String username, String password){
        //Arrange
        String expectedURL = "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.findElement(By.cssSelector("input[placeholder='Username']")).sendKeys(username);
        driver.findElement(By.name("password")).sendKeys(password);
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        //Actual
        String actualURL = driver.getCurrentUrl();
        //Assert
        assertEquals(actualURL, expectedURL);

    }


    @Test(dataProvider = "invalidCredentials", dependsOnMethods = {"resetCookies"}, testName = "TC2 - Invalid Login", description = "Test login with invalid credentials")
    public void testInvalidLogin(String username, String password){
        String expectedText = "Invalid credentials";
        driver.switchTo().newWindow(WindowType.TAB);
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.findElement(By.cssSelector("input[placeholder='Username']")).sendKeys(username);
        driver.findElement(By.name("password")).sendKeys(password);
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        WebElement errorMessage = driver.findElement(By.cssSelector(".oxd-text.oxd-text--p.oxd-alert-content-text"));

        String actualText = errorMessage.getText();

        assertEquals(actualText, expectedText);
    }

    @DataProvider(name = "invalidCredentials")
    public Object[][] invalidLoginData(){
        return new Object[][]{
                {"Admin", "password"},
                {"MyAdmin", "admin123"},
                {"MyAdmin", "admin12345"}
        };
    }

    @DataProvider(name = "validCredentials")
    public Object[][] loginData(){
        return new Object[][]{
                {"Admin", "admin123"}
        };
    }
}
