package Chapter4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Created by @author Kabelo Tlhape
 * Created on: 10/28/2025
 * HRMLogin:
 */
public class HRMLogin {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();

        try {
            Thread.sleep(6000);

            //username
            driver.findElement(By.cssSelector("input[placeholder='Username']")).sendKeys("Admin");
            //password
            driver.findElement(By.name("password")).sendKeys("admin123");
            //login button
            driver.findElement(By.cssSelector("button[type='submit']")).click();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }





    }
}
