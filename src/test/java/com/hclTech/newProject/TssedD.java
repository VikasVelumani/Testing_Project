package com.hclTech.newProject;

import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class TssedD {
	 WebDriver d;
	@BeforeSuite()
	public void cl() throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\v.vikas1\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.saucedemo.com/");
		//d.findElement(By.xpath("//*[@id=\"user-name\"]")).clear();
		//d.findElement(By.xpath("//*[@id=\"password\"]")).clear();
		//d.manage().deleteAllCookies(); 
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
 
	}
	
	@Test
	public void testcase() throws InterruptedException {
//		d.findElement(By.xpath("//*[@id=\"password\"]")).clear();
		d.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("standard_user");
		d.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret_sauce");
		String a = d.findElement(By.xpath("/html/body/div/div/div[2]/div[1]/div/div/form/div[2]/input")).getText();
		System.out.println(a);
		d.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		System.out.println("TestCase 1");
		if(d.getCurrentUrl().equals("https://www.saucedemo.com/inventory.html"))
			assertTrue(true);
		else
			assertTrue(false);
		 			
	}
	@Test(dependsOnMethods="testcase")
	 public void testcases1()
    {
   	 d.findElement(By.xpath("//*[@id=\"add-to-cart-sauce-labs-backpack\"]")).click();
   	 
    }
	@Test(dependsOnMethods="testcases1")
    public void removeCart(){
   	 d.findElement(By.xpath("//*[@id=\"remove-sauce-labs-backpack\"]")).click();
   	 
    }
	
	@AfterSuite
	public void driveClosure() {
		
		d.quit();
	}
}
	
