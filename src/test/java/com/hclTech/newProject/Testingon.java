package com.hclTech.newProject;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Testingon {
static WebDriver driver;
@BeforeAll
public static void setUp()
{
     //  System.setProperty("webdriver.chrome.driver", "C:\\Users\\v.vikas1\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe"); 
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.tutorialspoint.com/selenium/practice/text-box.php");
        //driver.manage().window().maximize();
		System.out.println("Browser is opened...");
}
@Test
public static void getUp() throws InterruptedException
{
	driver.findElement(By.xpath("//*[@id=\\\"navMenus\\\"]/li[5]/a")).click();
	Thread.sleep(3000);
	driver.findElement(By.xpath("/html/body/main/div/div/div[2]/button[1]")).click();
	Thread.sleep(3000);
}
@AfterAll
public static void endUp()
{
System.out.println("Browser closing....");

}
}
