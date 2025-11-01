package JavaScriptExecutor;

import org.openqa.selenium.By;
//import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class UploadFile {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeOptions options=new ChromeOptions();
		options.addArguments("start-maximized");
		WebDriver driver=new ChromeDriver(options);
		driver.get("https://testautomationpractice.blogspot.com/");
		//JavascriptExecutor js=(JavascriptExecutor)driver;
		driver.findElement(By.xpath("//input[@id='singleFileInput']")).sendKeys("C:\\Users\\Aarti\\OneDrive\\Desktop\\Selenium\\lenovo.jpg");
		Thread.sleep(1000);
		//driver.close();
		
	}

}
