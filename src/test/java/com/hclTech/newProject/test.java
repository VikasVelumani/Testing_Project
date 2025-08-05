package com.hclTech.newProject;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class test {
static WebDriver driver;
@BeforeAll
public static void setUp()
{
     //  System.setProperty("webdriver.chrome.driver", "C:\\Users\\v.vikas1\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe"); 
		driver=new ChromeDriver();
		System.out.println("Browser is opened...");
       driver.manage().window().maximize();
}
@Test
public void getUp() throws InterruptedException
{
	driver.get("https://www.saucedemo.com/");
	driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("standard_user");
	Thread.sleep(3000);
	driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret_sauce");
	Thread.sleep(3000);
	driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
	Thread.sleep(3000);
//	WebElement w1=driver.findElement(By.xpath("/html/body/div/div/div[2]/div[1]/div/div/form/div[3]/h3"));
//	String url=w1.getText();
//	System.out.println(url);
	driver.findElement(By.xpath("/html/body/div/div/div/div[2]/div/div/div/div[1]/div[2]/div[2]/button")).click();
	Thread.sleep(3000);
}
//@Test
//public void getUp1() throws InterruptedException
//{
//	
//} n
@AfterAll
public static void endUp()
{
System.out.println("Browser closing....");
}
}
