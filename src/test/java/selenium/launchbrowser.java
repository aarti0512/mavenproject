package selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class launchbrowser {
	public static void main(String[] args) throws InterruptedException  {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.kktravels.com/");
		driver.manage().window().maximize();
	    Thread.sleep(100);
		//driver.manage().window().minimize();
		//driver.manage().window().maximize();
		System.out.println(driver.getTitle());
		
		String actualTitle=driver.getTitle();
		if(actualTitle.equals("KK TRAVELS"))
		{
			System.out.println("Test Case Pass");
		}
		else
		{
			System.out.println("Test Case Fail");
		
		}
		//driver.quit();  //to close webpage 
		driver.close();  //to close webbrowser
	}


}
