package com.hclTech.newProject;
 
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.apache.commons.io.FileUtils;
 
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
 
public class Taking_Screenshots {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\v.vikas1\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
 
        try {
            driver.get("https://www.example.com");
 
            // Take screenshot
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
 
            // Generate timestamp
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
 
//            file path with timestamp
            String filePath = "C:\\Users\\v.vikas1\\eclipse-workspace\\newProject\\TakeScreenshot\\screenshot_" + timestamp + ".png";
 
            // Save screenshot
            FileUtils.copyFile(src, new File(filePath));
 
            System.out.println("Screenshot saved successfully at: " + filePath);
        } catch (IOException e) {
            System.out.println("Failed to save screenshot.");
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}
 
 