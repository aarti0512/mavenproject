package CommonlyUsedMethod;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

public class TestingUsingExcelData {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		// TODO Auto-generated method stub
		ChromeOptions options=new ChromeOptions();
		options.addArguments("start-maximized");
		options.addArguments("--disable-notifications");
		options.addArguments("--incognito");
		
		
		ChromeDriver driver=new ChromeDriver(options);
		driver.get("https://www.coverfox.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(100));
		driver.findElement(By.xpath("//div[text()='Female']")).click();
		CommonlyUsed.ts(driver, "FirstPage");
		driver.findElement(By.xpath("//div[@class='w--radio__option radio_selected']")).click();
		driver.findElement(By.xpath("//div[@class='next-btn']")).click();
		
		String file = System.getProperty("user.dir")+"\\FIS\\Book1.xlsx";
		
		String SheetName = "Sheet1";
		String age = CommonlyUsed.readDataFromExcel(file, SheetName, 0, 0);
		String pincode = CommonlyUsed.readDataFromExcel(file,SheetName, 0, 1);
	    String Mobilenum = CommonlyUsed.readDataFromExcel(file,SheetName, 0, 2);
	    
	    
		WebElement ageDropDown = driver.findElement(By.xpath("//select[@name='You']"));		  
		Select s = new Select(ageDropDown); 
		s.deselectByValue(age+"y");
		driver.findElement(By.xpath("//div[@class='next-btn']")).click();
		driver.findElement(By.xpath("//input[@type='number'])[1]")).sendKeys(pincode);
		driver.findElement(By.cssSelector("input#want-exprt")).sendKeys(Mobilenum);
		
		WebElement result = driver.findElement(By.xpath("//div[contain(text(),'48 matching Health')]"));
		String resultText = result.getText();
		
		
		int ListCount = driver.findElements(By.id("plans-list")).size();
		System.out.println(ListCount);
		
		
	}

}
