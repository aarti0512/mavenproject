package CommonlyUsedMethod;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;

import java.util.Date;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;


public class CommonlyUsed {

	public static void ts(WebDriver driver,String filename)
	{
		TakesScreenshot ts=(TakesScreenshot)driver;
		File src=ts.getScreenshotAs(OutputType.FILE);
		String timestamp=new SimpleDateFormat("yyyyMMddHHmmSS").format(new Date(0));
		File trg=new File(System.getProperty("user.dir")+"\\Screenshot\\"+filename+timestamp+".png");
		src.renameTo(trg);
				
	}
	public static String readDataFromExcel(String excelPath,String SheetName,int rownum,int cellValue) throws EncryptedDocumentException, IOException
	{
		FileInputStream myfile=new FileInputStream(excelPath);
		String Value= WorkbookFactory.create(myfile).getSheet(SheetName).getRow(rownum).getCell(cellValue).getStringCellValue();
		return Value;
		
	}

	}

