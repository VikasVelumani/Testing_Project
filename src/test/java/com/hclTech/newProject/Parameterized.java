package com.hclTech.newProject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Parameterized {
	WebDriver d;
	@BeforeSuite
	public void launch()  throws InterruptedException
	{
		System.setProperty("webdriver.chrome.driver","C:\\Users\\v.vikas1\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.saucedemo.com/");
		
	}
	@Test
	@Parameters({"username","password"})
	public void sendValues(String username, String password) throws InterruptedException
	
	{	
		
		d.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys(username);
		d.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys(password);
		System.out.print(username);
		System.out.print(password);
		Thread.sleep(3000);
		Thread.sleep(1000);
//		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
}
