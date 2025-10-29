package Chapter5;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

import java.time.Duration;
import java.util.NoSuchElementException;

/**
 * Created by @author Kabelo Tlhape
 * Created on: 10/28/2025
 * TheFluentWait: specifies the maximum duration the web driver will wait for a condition, as well as
 * the frequency with which we want to check the condition before throwing an
 * ElementNotVisibleException
 */
public class TheFluentWait {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/");
        driver.manage().window().maximize();

        driver.findElement(By.cssSelector("a[href='/dynamic_loading']")).click();
        driver.findElement(By.cssSelector("a[href='/dynamic_loading/1']")).click();
        driver.findElement(By.cssSelector("div[id='start'] button")).click();

        Wait<WebDriver> wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(10))
                        .pollingEvery(Duration.ofSeconds(2))
                                .ignoring(NoSuchElementException.class);

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#finish > h4")));


    }
}
