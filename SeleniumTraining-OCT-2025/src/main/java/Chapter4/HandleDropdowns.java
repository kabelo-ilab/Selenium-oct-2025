package Chapter4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

/**
 * Created by @author Kabelo Tlhape
 * Created on: 10/27/2025
 * HandleDropdowns:
 */
public class HandleDropdowns {
    public static void main(String[] args) {
       WebDriver driver = new EdgeDriver();
       driver.get("https://ironspider.ca/forms/dropdowns.htm");
       driver.manage().window().maximize();

        WebElement dropDownCoffee = driver.findElement(By.cssSelector("select[name='coffee']"));
        Select coffeeOptions = new Select(dropDownCoffee);

        coffeeOptions.selectByIndex(2);

        WebElement dropDownCoffeeAddOn = driver.findElement(By.name("coffee2"));
        Select coffeeAddOns = new Select(dropDownCoffeeAddOn);
        coffeeAddOns.deselectByValue("cream");
        coffeeAddOns.selectByValue("milk2");
        coffeeAddOns.selectByValue("honey");
        coffeeAddOns.selectByValue("muffin");

        List<WebElement> myOptions = coffeeAddOns.getAllSelectedOptions();

        System.out.println("I like my coffee with: \n");

        for(WebElement options : myOptions){
            System.out.print(options.getAttribute("text") + "   |   ");
        }



    }
}
