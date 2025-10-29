package Chapter7;

import com.google.common.io.Files;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;

/**
 * Created by @author Kabelo Tlhape
 * Created on: 10/29/2025
 * CaptureScreenShots:
 */
public class CaptureScreenShots {

    static  WebDriver driver;
    public static void main(String[] args) {

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/");
        captureImage();
        driver.navigate().to("https://the-internet.herokuapp.com/dynamic_content");
        captureImage();

    }

    static void captureImage(){
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(Calendar.getInstance().getTime());
        try {
            //Take a screenshot
            File sourceFile = ((TakesScreenshot) (driver))
                    .getScreenshotAs(OutputType.FILE);

            //test image_20251029_090425.png
            String imageName = "_" + timeStamp + ".png";
            File destinationFile = new File("src/main/resources/Screenshots/test image" + imageName);
            //move the source file from memory to physical location
            Files.move(sourceFile, destinationFile);
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
