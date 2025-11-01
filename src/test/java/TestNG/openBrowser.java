package TestNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class openBrowser {
  @Test
  public void f() throws InterruptedException {
	  WebDriver driver=new ChromeDriver();
	  driver.get("https://www.facebook.com/");
	  driver.manage().window().maximize();
	  Thread.sleep(1000);
	  
  }
  @Test(priority = -1)   //open youtube browser 1st
  public void f1() throws InterruptedException {
	  WebDriver driver=new ChromeDriver();
	  driver.get("https://www.youtube.com/");
	  driver.manage().window().maximize();
	  Thread.sleep(1000);
	  
  }
}
