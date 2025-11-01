package TakesScreenShot;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import com.google.common.io.Files;

public class FullWebPage {
	public static void main(String args[]) throws IOException
	{
		ChromeOptions options=new ChromeOptions();
		options.addArguments("start-maximized");
		WebDriver driver=new ChromeDriver(options);
		driver.get("https://www.nopcommerce.com/en");
		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		File dst=new File("C:\\Users\\Aarti\\OneDrive\\Desktop\\Selenium\\test.jpg");
		Files.copy(src, dst);
		driver.close();
		
	}

}
