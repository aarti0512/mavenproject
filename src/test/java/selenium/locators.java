package selenium;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class locators {
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.kktravels.com");
		driver.manage().window().maximize();
		String actualTitle=driver.getTitle();
		System.out.println(actualTitle);
		
		boolean logo=driver.findElement(By.className("secPad")).isDisplayed();
		System.out.println("Logo Status:"+logo);
		
		driver.findElement(By.id("print")).click();
		
		
		
		Thread.sleep(3000);
		driver.close();
	}


}
