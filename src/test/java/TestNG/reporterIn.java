package TestNG;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class reporterIn {
	 protected static WebDriver driver;
  @Test
 
  public void openBrowser() {
	  ChromeOptions options=new ChromeOptions();
		options.addArguments("start-maximized");
		options.addArguments("--disable-notifications");
		options.addArguments("--incognito");
		
		
		WebDriver driver=new ChromeDriver(options);
		driver.get("https://www.coverfox.com/");
		Reporter.log("Launching Browser",true);
		driver.manage().window().maximize();
		Reporter.log("Waiting...",true);
		
		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(100));
		
  }
  public void closeBrowser()
  {
	  Reporter.log("Closing Browser",true);
	  
	  driver.quit();
  }
}
