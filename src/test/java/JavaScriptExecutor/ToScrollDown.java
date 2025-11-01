package JavaScriptExecutor;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ToScrollDown {

	public static void main(String[] args) throws InterruptedException {
		ChromeOptions options=new ChromeOptions();
		options.addArguments("start-maximized");
		
		WebDriver driver=new ChromeDriver(options);
		driver.get("https://testautomationpractice.blogspot.com/");
		//driver.manage().window().maximize();
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,1600)","");
		WebElement homebutton = driver.findElement(By.xpath("//a[contains(text(),'Home')][2]"));
		js.executeScript("arguments[0].ScrollIntoView();", homebutton);
		System.out.println(js.executeScript("returnwindow.pageyoffset();"));
		Thread.sleep(1000);
		driver.close();
	}

}
