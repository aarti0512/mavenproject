package ActionClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseEvent {

	public static void main (String args[] ) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://vinothqaacademy.com/mouse-event/");
		driver.manage().window().maximize();
		
		Actions action=new Actions(driver);
		
		WebElement singleclick = driver.findElement(By.id("textbox"));
		action.click(singleclick).perform();  //OR
		//action.moveToElement(singleclick).click().build().perform();
		
		Thread.sleep(1000);
		
		
		
		driver.close();
		

	}

}
