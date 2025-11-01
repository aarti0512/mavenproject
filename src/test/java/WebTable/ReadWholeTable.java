package WebTable;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ReadWholeTable {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(100));
		
		List<WebElement> row1 = driver.findElements(By.xpath("//table[@name='courses']/tbody/tr"));
		for(WebElement srow:row1)
		{
			List<WebElement> col1 = srow.findElements(By.tagName("td"));
			for(WebElement scol: col1)
			{
				System.out.println(scol.getText());
			}
		}
		Thread.sleep(1000);
		driver.close();
	}

}
