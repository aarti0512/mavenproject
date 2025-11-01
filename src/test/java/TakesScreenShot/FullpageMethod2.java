//Not Working
package TakesScreenShot;

import java.io.File;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import net.bytebuddy.utility.RandomString;

public class FullpageMethod2 {
	static WebDriver driver;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeOptions options=new ChromeOptions();
		options.addArguments("start-maximized");
		//options.addArguments("");
		driver=new ChromeDriver(options);
		driver.get("https://www.ixigo.com/");
		String test="Ixigo";
		FullpageMethod2.Takescreenshot(test);
		driver.close();
	}
	static void Takescreenshot(String text)
	{
		String random=RandomString.make(10);
		//TakesScreenshot driver;
		File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		File dst=new File(System.getProperty("C:\\Users\\Aarti\\OneDrive\\Desktop\\Selenium\\  "+text+"-"+random+".png"));
		src.renameTo(dst);
		
	}

}
