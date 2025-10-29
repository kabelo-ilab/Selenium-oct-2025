package Chapter3;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Created by @author Kabelo Tlhape
 * Created on: 10/27/2025
 * GetStarted:
 */
public class GetStarted {
    public static void main(String[] args) {
        //instantiate a webdriver object
        WebDriver driver = new ChromeDriver();
        //Open a URL
        driver.get("https://www.selenium.dev/");
        //Maximise the window
      driver.manage().window().maximize();

      System.out.println("Title: " + driver.getTitle());
      System.out.println("URL: " + driver.getCurrentUrl());
      System.out.println("Window ID: " + driver.getWindowHandle());

        System.out.println("========================================");
        //Open a new tab
        driver.switchTo().newWindow(WindowType.TAB);
        //Open a URL
        driver.navigate().to("https://www.ilabquality.com/");
        driver.navigate().to("https://www.ilabquality.com/training/");

        driver.navigate().back();
        //driver.navigate().forward();

        System.out.println("Title: " + driver.getTitle());
        System.out.println("URL: " + driver.getCurrentUrl());
        System.out.println("Window ID: " + driver.getWindowHandle());

        System.out.println("========================================");

        //open a new window
        driver.switchTo().newWindow(WindowType.WINDOW);
        driver.get("https://www.selenium.dev/selenium/docs/api/java/index.html");

        System.out.println("Title: " + driver.getTitle());
        System.out.println("URL: " + driver.getCurrentUrl());
        System.out.println("Window ID: " + driver.getWindowHandle());
    }
}
