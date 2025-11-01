package Framework;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class fm1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized");
		options.addArguments("--inncognito");
		options.addArguments("--disable-notifications");
		
		WebDriver driver = new ChromeDriver(options);
		driver.get("https://www.coverfox.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(100));
		driver.findElement(By.xpath("//div[text()='Male']")).click();
		driver.findElement(By.xpath("//button[text()='Get Started']")).click();
		Thread.sleep(100);
		driver.findElement(By.xpath("(//div[@class='ms-title'])[1]")).click();
		driver.findElement(By.xpath("(//div[@class='ms-title'])[5]")).click();
		
	}

}
