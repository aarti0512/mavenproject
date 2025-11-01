package JavaScriptExecutor;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class Sliderange {

	public static void main(String[] args) {
		
		ChromeOptions options=new ChromeOptions();
		options.addArguments("start-maximized");
		WebDriver driver=new ChromeDriver(options);
		driver.get("https://testautomationpractice.blogspot.com/");
		WebElement min = driver.findElement(By.xpath("//span[@tabindex=0]"));
		System.out.println(min.getLocation());
		Actions action=new Actions(driver);
		action.dragAndDropBy(min, 1000, 2024).perform();
		System.out.println(min.getLocation());
		
		
	}

}
