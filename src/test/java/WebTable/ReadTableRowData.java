package WebTable;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ReadTableRowData {

	//private static int  column;

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(100));
		
	/*	String  s= driver.findElement(By.xpath("//table[@name='courses']/tbody/tr")).getText(); //read 1st single row
		System.out.println(s);
		*/
		
		//read specific row and column data
		
		int row= driver.findElements(By.xpath("//table[@name='courses']/tbody/tr")).size();
		//int column = driver.findElements(By.xpath("//table[@name='courses']/tbody/tr[1]/th")).size();
		
		for(int i=2;i<row;i++)
		{
			String data= driver.findElement(By.xpath("//table[@name='courses']/tbody/tr["+i+"]/td[2]")).getText();  //2nd column data
			System.out.println(data);
		}
		
		Thread.sleep(1000);
		driver.close();
	}


}
