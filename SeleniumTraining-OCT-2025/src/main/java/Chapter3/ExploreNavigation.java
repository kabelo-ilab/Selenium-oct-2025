package Chapter3;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Created by @author Kabelo Tlhape
 * Created on: 10/27/2025
 * ExploreNavigation: Explore navigation between tabs and windows
 */
public class ExploreNavigation {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.selenium.dev/");

        String strSeleniumWindow = driver.getWindowHandle();

        driver.switchTo().newWindow(WindowType.WINDOW);
        driver.get("https://www.ilabquality.com/training/");

        String strILABWindow = driver.getWindowHandle();

        System.out.println("Selenium ID: " + strSeleniumWindow);
        System.out.println("iLAB ID: " + strILABWindow);

        //switch to selenium
        driver.switchTo().window(strSeleniumWindow);

    }
}
