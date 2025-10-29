package Chapter5;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Created by @author Kabelo Tlhape
 * Created on: 10/28/2025
 * TheExplicitWait: allow us to use them only when we need to, we can use them in places that we
 * know that our application needs to wait
 */
public class TheExplicitWait {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();

        //username
        WebElement txtUsername = new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("input[placeholder='Username']")));

        txtUsername.sendKeys("Admin");

        //password
        driver.findElement(By.name("password")).sendKeys("admin123");
        //login button
        driver.findElement(By.cssSelector("button[type='submit']")).click();
    }
}
