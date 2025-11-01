package POMUse;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import CommonlyUsedMethod.CommonlyUsed;

public class TC_01 {
	public static void main(String args[]) throws EncryptedDocumentException, IOException, InterruptedException
	{
		ChromeOptions options=new ChromeOptions();
		options.addArguments("Start-maximized");
		options.addArguments("--incognito");
		options.addArguments("--disable-notifications");
		WebDriver driver=new ChromeDriver(options);
		driver.get("https://www.coverfox.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(1000));
		
		coverfoxHomePage homepage=new coverfoxHomePage(driver);
		homepage.ClickongenderButton();
	
		CoverFoxHealthPage healthpage=new CoverFoxHealthPage(driver);
		healthpage.ReadTitle();
		healthpage.ClickonNextButton();
		
		MemberDetailsPage memberdetail=new MemberDetailsPage(driver);
		String excelpath = System.getProperty("user.dir")+"TestData\\Book1.xlsx";
		String sheetname = "Sheet1";
		memberdetail.selectAge(CommonlyUsed.readDataFromExcel(excelpath, sheetname, 4 , 0));
		
		
		AddressDetails add=new AddressDetails(driver);
		add.enteringpincode(CommonlyUsed.readDataFromExcel(excelpath, sheetname, 4, 1));
		add.EnteringMobileNumber(CommonlyUsed.readDataFromExcel(excelpath, sheetname, 4, 2));
		Thread.sleep(1000);
		
		CommonlyUsed.ts(driver, "AddressDetailsPage");
		
		Thread.sleep(1000);
		
		ResultPage r=new ResultPage();
		r.ValidateResult();
		
		driver.close();
	}

}
