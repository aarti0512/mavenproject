package TestNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class CrossBrowserTesting {
	
	WebDriver driver;
	@Parameters("Browser")
	@BeforeMethod
	public void setup(String browser)
	{
		if (browser.equalsIgnoreCase("firefox"))
		{
			driver=new FirefoxDriver();
		}
		else if(browser.equalsIgnoreCase("chrome"))
		{
			driver=new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("edge"))
		{
			driver=new EdgeDriver();
		}
		else
		{
			throw new IllegalArgumentException("Unsupported Browser:"+browser);
			
		}
		driver.manage().window().maximize();
	}
  @Test
  public void f() {
	  driver.get("https://www.coverfox.com/");
	  System.out.println(driver.getTitle());
  }
}
