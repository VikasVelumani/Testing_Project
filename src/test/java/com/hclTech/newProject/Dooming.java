package com.hclTech.newProject;
 


import static org.testng.Assert.assertTrue;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;
 
public class Dooming {
	static WebDriver d;
//	@BeforeMethod
//	public void launchBrowser() {
//	}
//	
	@BeforeMethod(groups= {"smoke"})
	public void cl() throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\v.vikas1\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.saucedemo.com/");
		d.findElement(By.xpath("//*[@id=\"user-name\"]")).clear();
		d.findElement(By.xpath("//*[@id=\"password\"]")).clear();
		d.manage().deleteAllCookies();
//		String a = d.findElement(By.xpath("/html/body/div/div/div[2]/div[1]/div/div/form/div[2]/input")).getText();
//		System.out.println(a);
 
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
 
	}
	
	@Test(groups= {"smoke"})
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
	@Test (priority=1)
	public void testcase2() throws InterruptedException {
		d.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("standarduser");
		d.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret_sauce");
		String a = d.findElement(By.xpath("/html/body/div/div/div[2]/div[1]/div/div/form/div[2]/input")).getText();
		System.out.println(a);
		d.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		if(d.getCurrentUrl().equals("https://www.saucedemo.com/inventory.html"))
			assertTrue(true);
		else
			assertTrue(false);
		
	}
	@Test (priority=2)
	public void testcase3() throws InterruptedException {
		d.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("standard_user");
		d.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secretsauce");
		d.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		String a = d.findElement(By.xpath("/html/body/div/div/div[2]/div[1]/div/div/form/div[2]/input")).getText();
		System.out.println(a);
		System.out.println("TestCase 3");
		if(d.getCurrentUrl().equals("https://www.saucedemo.com/inventory.html"))
			assertTrue(true);
		else
			assertTrue(false);
	}
	
	@Test(priority=3)
	public void skip() throws InterruptedException {
		d.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("stan");
		d.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secrkjdsfdshfkjdshfet_sauce");
		d.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		String a = d.findElement(By.xpath("/html/body/div/div/div[2]/div[1]/div/div/form/div[2]/input")).getText();
		System.out.println(a);
		System.out.println("Skipped");
		if(d.getCurrentUrl().equals("https://www.saucedemo.com/inventory.html"))
			assertTrue(true);
		else
			assertTrue(false);}
	
	@Test (priority=4)
	public void tc4() throws InterruptedException {
		d.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("abraham");
		d.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret_sauce");
		d.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		String a = d.findElement(By.xpath("/html/body/div/div/div[2]/div[1]/div/div/form/div[2]/input")).getText();
		System.out.println(a);
		System.out.println("Ignored...");
		if(d.getCurrentUrl().equals("https://www.saucedemo.com/inventory.html"))
			assertTrue(true);
		else
			assertTrue(false);
	}
	
	@Test (priority=5)
	public void tc5() throws InterruptedException {
		d.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("");
		d.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret_sauce");
		d.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		String a = d.findElement(By.xpath("/html/body/div/div/div[2]/div[1]/div/div/form/div[2]/input")).getText();
		System.out.println(a);
		System.out.println("Ignored...");
		if(d.getCurrentUrl().equals("https://www.saucedemo.com/inventory.html"))
			assertTrue(true);
		else
			assertTrue(false);
	}
 
	
	@Test (priority=6)
	public void tc6() throws InterruptedException {
		d.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("standard_user");
		d.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("  ");
		d.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		String a = d.findElement(By.xpath("/html/body/div/div/div[2]/div[1]/div/div/form/div[2]/input")).getText();
		System.out.println(a);
		System.out.println("Ignored...");
		if(d.getCurrentUrl().equals("https://www.saucedemo.com/inventory.html"))
			assertTrue(true);
		else
			assertTrue(false);
	}
 
	
	@Test (priority=7)
	public void tc7() throws InterruptedException {
		d.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("      ");
		d.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("            ");
		d.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		String a = d.findElement(By.xpath("/html/body/div/div/div[2]/div[1]/div/div/form/div[2]/input")).getText();
		System.out.println(a);
		System.out.println("Ignored...");
		if(d.getCurrentUrl().equals("https://www.saucedemo.com/inventory.html"))
			assertTrue(true);
		else
			assertTrue(false);
	}
	
 
	
	@Test (priority=8)
	public void tc8() throws InterruptedException {
		d.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("343_:-()");
		d.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("hacker");
		d.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		String a = d.findElement(By.xpath("/html/body/div/div/div[2]/div[1]/div/div/form/div[2]/input")).getText();
		System.out.println(a);
		System.out.println("Ignored...");
		if(d.getCurrentUrl().equals("https://www.saucedemo.com/inventory.html"))
			assertTrue(true);
		else
			assertTrue(false);
	}
	
 
	
	@Test (priority=9)
	public void tc9() throws InterruptedException {
		d.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("a6565B43");
		d.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("123A|3|2@h/-\\|\\/|");
		d.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		String a = d.findElement(By.xpath("/html/body/div/div/div[2]/div[1]/div/div/form/div[2]/input")).getText();
		System.out.println(a);
		System.out.println("Ignored...");
		if(d.getCurrentUrl().equals("https://www.saucedemo.com/inventory.html"))
			assertTrue(true);
		else
			assertTrue(false);
		
	}
		
	@Test (priority=10)
	public void tc10() throws InterruptedException {
		d.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("standa\n\\rd_user");
		d.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret_\nsauce");
		d.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		String a = d.findElement(By.xpath("/html/body/div/div/div[2]/div[1]/div/div/form/div[2]/input")).getText();
		System.out.println(a);
		System.out.println("Ignored...");
		if(d.getCurrentUrl().equals("https://www.saucedemo.com/inventory.html"))
			assertTrue(true);
		else
			assertTrue(false);
	}	
	
	
	@AfterMethod
	public void driveClosure() {
		
		d.quit();
	}
}
		
	