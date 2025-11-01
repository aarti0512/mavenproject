package Framework;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

public class Framework1 {

	public static void main(String[] args) throws InterruptedException {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized");
		options.addArguments("--inncognito");
		options.addArguments("--disable-notifications");
		
		WebDriver driver = new ChromeDriver(options);
		driver.get("https://www.coverfox.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(100));
		driver.findElement(By.xpath("//div[text()='Male']")).click();
		
		Thread.sleep(100);
		driver.findElement(By.xpath("(//div[@class='ms-title'])[2]")).click();
		driver.findElement(By.xpath("//div[normalize-space(text())='Daughter']")).click();
		WebElement plusbutton = driver.findElement(By.xpath("//div[contains(text(), '+')]"));
		WebElement countElement = driver.findElement(By.xpath("//div[contains(@class,\"ms-count\")]"));
		
		int previouscount = Integer.parseInt(countElement.getText());
		
		for(int i = 0;i <3; i++ ) {
			
			plusbutton.click();
			
			Thread.sleep(100);
			
			int currentCount = Integer.parseInt(countElement.getText());
			
			
			if(previouscount<currentCount) {
				
				
				System.out.println("Count Increased to"+ currentCount);
			}
			
			else {
				
				
				System.out.println("Count is not increased" + previouscount + "CurrentCount"+ currentCount);
			}
			
			if(countElement.isDisplayed()) {
				
				System.out.println("Count is displayed");
			}
			else {
				
				System.out.println("Count is not displyed ");
			}
			 previouscount=currentCount;			
			
		}
		
		
		driver.findElement(By.xpath("//div[normalize-space(text())='Next']")).click();
		Thread.sleep(1000);
		
		
		WebElement ageDropDown  = driver.findElement(By.name("You"));
		
		
		Select select = new Select(ageDropDown);
		for (int age=18; age<=21; age++) {
			
			
			String value = age +"y";
			select.selectByValue(value);	
			
			Thread.sleep(1000);
			String selectedValue = select.getFirstSelectedOption().getText();
			
			if(selectedValue.contains(String.valueOf(age))) {
				System.out.println("ages is selected");}
				
				else {
					System.out.println("age is not selected");
				}
				
				
			}
			
	

	}

}