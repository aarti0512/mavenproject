package TakesScreenShot;

import java.io.File;
import java.io.IOException;
import java.sql.Date;
import java.text.SimpleDateFormat;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.google.common.io.Files;

public class FullScreenMethod4{
	public static void main(String args[]) throws IOException
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://kite.zerodha.com/");
		driver.manage().window().maximize();
		String ImgName="kitezeroda";
		String Timestamp=new SimpleDateFormat("yyyy.mm.dd.hh.mm.ss").format(new Date(0));
		System.out.println(Timestamp);
		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		String path=".//Screenshot//";
		File dst=new File(path+"-"+ImgName+"-"+Timestamp+".png");
		Files.copy(src, dst);
		driver.close();
	}

}
