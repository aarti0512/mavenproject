package Framework;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

public class Famrework1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeOptions options=new ChromeOptions();
		options.addArguments("start-maximized");
		options.addArguments("--disable-notifications");
		options.addArguments("--incognito");
		
		
		WebDriver driver=new ChromeDriver(options);
		driver.get("https://www.coverfox.com/");
		driver.manage().window().maximize();

		
		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(100));
		
		driver.findElement(By.xpath("//div[text()='Male']")).click();
		Thread.sleep(100);
		
		driver.findElement(By.xpath("(//div[@class='ms-title'])[2]")).click();
		Thread.sleep(100);
		
		driver.findElement(By.xpath("//div[text()='Daughter']")).click();
		
		 WebElement plusbutton = driver.findElement(By.xpath("//div[contains(text(),'+')]"));
		 WebElement countElement = driver.findElement(By.xpath("//div[contains(@class,'ms-count')]"));
		 
		 int previoscount=Integer.parseInt(countElement.getText());
		 for(int i=0;i<3;i++)
		 {
			 plusbutton.click();
			 Thread.sleep(100);
			 
			 int currentcount=Integer.parseInt(countElement.getText());
				 
			 if(previoscount<currentcount)
			 {
				 System.out.println("Count Incresed to: "+currentcount);
			 }
			 else
			 {
				 System.out.println("Count Not Incresed:"+previoscount);
			 }
			 if(countElement.isDisplayed())
			 {
				 System.out.println("Count is displayed");
			 }
			 else
			 {
				 System.out.println("Count is not displayed");
			 }
			 previoscount=currentcount;
		 }
		 
		 driver.findElement(By.xpath("//div[text()=' Next ']")).click();
		 Thread.sleep(100);
		 
		 WebElement agedropdown = driver.findElement(By.name("You"));
		 
		 Select select=new Select(agedropdown);
		 for(int age=18;age<=21;age++)
		 {
			 String value=age+ "y";
			 select.selectByValue(value);
			 Thread.sleep(100);
			 String selectedValue=select.getFirstSelectedOption().getText();
			 if(selectedValue.contains(String.valueOf(age)))
			 {
				 System.out.println("Age is selected");
			 }
			 else
			 {
				 System.out.println("Age is not selected");
			 }
		 }
		 
		 driver.findElement(By.xpath("//select[@id='Age-You']")).sendKeys("50");
		 
		 driver.findElement(By.xpath("//select[@id='Age-Spouse']")).sendKeys("45");
		 
		 driver.findElement(By.xpath("//select[@id='Age-Daughter-0']")).sendKeys("19");
		 
		 driver.findElement(By.xpath("//select[@id='Age-Daughter-1']")).sendKeys("17");
		 
		 driver.findElement(By.xpath("//select[@id='Age-Daughter-2']")).sendKeys("16");
		 
		 driver.findElement(By.xpath("//select[@id='Age-Daughter-3']")).sendKeys("12");
		 
		 driver.findElement(By.xpath("//div[text()='Next']")).click();
		 driver.findElement(By.xpath("//input[@class='mp-input-text']")).sendKeys("425201");
		 driver.findElement(By.xpath("//input[@id=\"want-expert\"]")).sendKeys("9897969594");
		 driver.findElement(By.xpath("//div[@class='next-btn']")).click();
		 
		driver.close();
	}
}