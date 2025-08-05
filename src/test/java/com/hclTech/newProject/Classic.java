package com.hclTech.newProject;
 
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.*;
 
public class Classic {
 
     EdgeDriver driver;
    WebElement w1;
 
    // 1. Setup EdgeDriver path
    @BeforeSuite
    public void setupDriverPath() {
    	System.setProperty("webdriver.edge.driver", "C:\\Users\\v.vikas1\\Downloads\\edgedriver_win64\\msedgedriver.exe") ;
    }
 
    // 2. Launch browser
    @BeforeClass
    public void launchBrowser() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
    }
 
    // 3. Navigate to SauceDemo
    @BeforeMethod
    public void navigateToSite() {
        driver.get("https://www.saucedemo.com/");
    }
     
    // 4. Enter username
    public void enterUsername(String username) throws InterruptedException {
        driver.findElement(By.id("user-name")).sendKeys(username);
        Thread.sleep(3000);
    }
    // 5. Enter password
    public void enterPassword(String password) throws InterruptedException {
        driver.findElement(By.id("password")).sendKeys(password);
        Thread.sleep(3000);
    }
 
    // 6. Click login
    public void clickLogin() throws InterruptedException {
        driver.findElement(By.id("login-button")).click();
        Thread.sleep(3000);
    }
 
    //7.adding materials to the cart
     public  void addCart() throws InterruptedException
     {
    	 driver.findElement(By.id("remove-sauce-labs-backpack")).click();
    	 Thread.sleep(3000);
     }
 
     public void removeCart() throws InterruptedException{
    	 driver.findElement(By.xpath("//*[@id=\"remove-sauce-labs-backpack\"]")).click();
    	 Thread.sleep(3000);
     }
     //get text1
     public void getText1()
     {
    	w1= driver.findElement(By.xpath("//*[@id=\"inventory_container\"]/div/div[1]/div[2]/div[1]/div"));
    	System.out.println(w1.getText());  
    	
     }
    
    // 7. Validate login success
    @Test(priority=1)
    public void testLoginSuccess() throws InterruptedException {
        enterUsername("standard_user");
        enterPassword("secret_sauce");
        clickLogin();
    	 Assert.assertTrue(driver.getCurrentUrl().contains("inventory"), "Login failed or did not redirect to inventory page");
         
        
    }
    @Test(priority=2)
   public void addingtheproduct() throws InterruptedException
   {
    	addCart();
    	System.out.println("Add");   
  }
    @Test(priority=3)
    public void removethecart() throws InterruptedException
    {
    	 removeCart();
    	 System.out.println("Remove");
    }
    @Test(enabled=false)
    public void runTest()
    {
    	getText1();
    	
    }
    

    // 8. Logout (optional)
    @AfterMethod
    public void logoutIfLoggedIn() {
        try {
            driver.findElement(By.id("react-burger-menu-btn")).click();
            Thread.sleep(3000);
            driver.findElement(By.id("logout_sidebar_link")).click();
            Thread.sleep(3000);
        } catch (Exception e) {
            System.out.println("Logout skipped: " + e.getMessage());
        }
    }
 
    // 9. Close browser
    @AfterClass
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
            System.out.println("Browser closed");
        }
    }
}
 
 
 