package TestNG;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;

public class HardAssertion1 {
  public WebDriver driver;
 
  @BeforeMethod
  public void setup() {
		ChromeOptions options=new ChromeOptions();
		options.addArguments("--headless");
		driver=new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
  }
  @Test
  public void f()
  {
	  WebElement username = driver.findElement(By.name("username"));
	  WebElement password = driver.findElement(By.name("password"));
	  
	  Assert.assertTrue(username.isDisplayed(),"Assertion Fail:Username field is not displayed");
	  username.sendKeys("Admin");
	  Assert.assertTrue(password.isDisplayed(),"Assertion Fail:Password field is not displayed");
	  password.sendKeys("admin123");
	  String expected="Dashboard";
	  WebElement dashboard = driver.findElement(By.xpath("//h6[text()='Dashboard']"));
	  String actual=dashboard.getText();
	  Assert.assertEquals(expected, actual,"Assertion FAiled: Name is not matching");
	  String actual1=driver.getTitle();
	  System.out.println(actual1);
	  Assert.assertEquals(expected, actual1,"Assertion FAiled: Name is not matching");
	  
  }

  @AfterMethod
  public void closeBrowser() {
	  
	 System.out.println("Browser closed..");
	 driver.quit();
  }

}
