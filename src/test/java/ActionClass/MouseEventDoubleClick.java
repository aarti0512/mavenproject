package ActionClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseEventDoubleClick {
	public static void main(String args[]) throws InterruptedException
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://vinothqaacademy.com/mouse-event/");
		driver.manage().window().maximize();
		
		Actions action=new Actions(driver);
		
		WebElement DoubleClick = driver.findElement(By.id("dblclick"));
		action.moveToElement(DoubleClick).contextClick().build().perform();
		
		Thread.sleep(1000);
	}

}
