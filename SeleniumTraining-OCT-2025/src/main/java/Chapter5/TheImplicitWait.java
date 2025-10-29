package Chapter5;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

/**
 * Created by @author Kabelo Tlhape
 * Created on: 10/28/2025
 * TheImplicitWait: used to tell the web driver to wait for a certain amount of time
 * before it can throw a NoSuchElementException
 */
public class TheImplicitWait {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();
        //instruct the driver to wait for 5 seconds

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        //username
        driver.findElement(By.cssSelector("input[placeholder='Username']")).sendKeys("Admin");
        //password
        driver.findElement(By.name("password")).sendKeys("admin123");
        //login button
        driver.findElement(By.cssSelector("button[type='submit']")).click();
    }
}
