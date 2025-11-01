package selenium;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class checkbox {
	
	public static void main(String args[]) throws InterruptedException
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationcentral.com/demo/checkboxes.html");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(100));
		
		
		driver.findElement(By.xpath("//span[contains(text(),'Option 1')][1]")).click();   //select single checkbox
		
		WebElement cb= driver.findElement(By.xpath("//span[contains(text(),'Option 1')][1]"));   //select single checkbox and again unselect
		cb.click();
		Thread.sleep(1000); 
		//cb.click();
		
		
		
		/****************************************/
		
		List <WebElement> chbx = driver.findElements(By.xpath("//label[@class='simple-checkbox-container']"));  //Select Multiple Checkboxes
		for(int i=0;i<chbx.size();i++)
		{
			chbx.get(i).click();
		}
		
		
		Thread.sleep(1000);
		driver.close();
	}
	
}
