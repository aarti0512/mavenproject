package TakesScreenShot;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Specificareatofolder {
	public static void main(String args[])
	{
		ChromeOptions options=new ChromeOptions();
		options.addArguments("start-maximized");
		WebDriver driver=new ChromeDriver(options);
		driver.get("https://www.nopcommerce.com/en");
		TakesScreenshot ts=(TakesScreenshot)driver;
		WebElement features = driver.findElement(By.xpath("//div[@class='page-body']"));
		File src = features.getScreenshotAs(OutputType.FILE);
		File dst=new File(System.getProperty("user.dir")+"\\Screenshot\\test2.jpg");
		src.renameTo(dst);
		driver.close();
	}
}
