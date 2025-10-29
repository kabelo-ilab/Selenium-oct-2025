package Chapter4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import java.util.List;

/**
 * Created by @author Kabelo Tlhape
 * Created on: 10/27/2025
 * LocateWebElements:
 */
public class LocateWebElements {

    static WebDriver driver;
    public static void main(String[] args) {
        driver = new EdgeDriver();
        driver.get("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");

        locateByName();
        locateByAbsXPath();
        locateById();
        //locateByClass();
        locateByCSS();
        locateByRelXPath();
        //locateByPartialLinkText();
    }

    static void locateByName(){

        WebElement txtFirstname = driver.findElement(By.name("name"));
        txtFirstname.sendKeys("Tom Smith");

        System.out.println("Text: " + txtFirstname.getText());
        System.out.println("Tag: " + txtFirstname.getTagName());
        System.out.println("Name: " + txtFirstname.getAccessibleName());
        System.out.println("Type: " + txtFirstname.getAttribute("type"));

    }

    static void locateById(){

        driver.findElement(By.id("email")).sendKeys("test@gmail.com");

    }

    static void locateByClass(){

        List<WebElement> myElements = driver.findElements(By.className("form-control"));

        for(WebElement element : myElements){
            System.out.println("Text: " + element.getText());
            System.out.println("Tag: " + element.getTagName());
            System.out.println("Name: " + element.getAccessibleName());
            System.out.println("Type: " + element.getAttribute("type"));

            System.out.println("-------------------------------------------------");
        }

    }

    static void locateByPartialLinkText(){
        WebElement lblHeading = driver.findElement(By.partialLinkText("Tutorial"));
        lblHeading.click();

        System.out.println("Text: " + lblHeading.getText());
        System.out.println("Tag: " + lblHeading.getTagName());
        System.out.println("Name: " + lblHeading.getAccessibleName());
        System.out.println("Title: " + lblHeading.getAttribute("title"));
        System.out.println("Link: " + lblHeading.getAttribute("href"));

    }

    static void locateByCSS(){
        driver.findElement(By.cssSelector("input[id='mobile']")).sendKeys("011234567");
        driver.findElement(By.cssSelector("input[name='subjects']")).sendKeys("Selenium");

    }

    static void locateByLinkText(){
       WebElement lblHeading = driver.findElement(By.linkText("Selenium Tutorial"));
       lblHeading.click();

        System.out.println("Text: " + lblHeading.getText());
        System.out.println("Tag: " + lblHeading.getTagName());
        System.out.println("Name: " + lblHeading.getAccessibleName());
        System.out.println("Title: " + lblHeading.getAttribute("title"));
        System.out.println("Link: " + lblHeading.getAttribute("href"));

    }

    static void locateByAbsXPath(){
        driver.findElement(By.xpath("/html/body/main/div/div/div[2]/form/div[3]/div/div/div[2]/input"))
                .click();
    }

    static void locateByRelXPath(){
        driver.findElement(By.xpath("//textarea[@id='picture' or @placeholder='Currend Address']"))
                .sendKeys("123 Rivonia Street\nSandton\n1234");
    }
}
