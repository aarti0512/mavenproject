package selenium;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;



public class testcasesbyxpath {
	public static void main(String[] args) throws InterruptedException  {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.kktravels.com");
		driver.manage().window().maximize();
	    //Thread.sleep(100);
		//driver.manage().window().minimize();
		//driver.manage().window().maximize();
		System.out.println("Title of Webpage:"+driver.getTitle());
		
		String actualTitle=driver.getTitle();
		if(actualTitle.equals("KK TRAVELS"))
		{
			System.out.println("Test Case1 Pass");
		}
		else
		{
			System.out.println("Test Case1 Fail");
		
		}
		
		System.out.println("Clicking On customer Login Button");
		driver.findElement(By.xpath("//button[text()='LOGIN']")).click(); //x-path by text
		System.out.println("Test Case2 Pass");
	
		String eurl="https://www.kktravels.com";
		String ourl=driver.getCurrentUrl();
		System.out.println(ourl);
		if(eurl.equals(ourl))
		{
			System.out.println("Test case3 pass:URL Match");
		}
		else
		{
			System.out.println("Test case 3 fail:URL not Match");
		}
		
		driver.navigate().back();
		
		String msg="Recognized as a Tourist Transport Operator by Travel Trade Division, Ministry of Tourism, Government of India.";
		String s=driver.findElement(By.xpath("//p[contains(text(),'Travel')]")).getText(); //x-path by text
		if(msg.equals(s))
		{
			System.out.println("Test case4 pass:Text Match");
		}
		else
		{
			System.out.println("Test Case4 Fail:Text not Match");
		}
		
		
		driver.findElement(By.xpath("//button[contains(@id,'fever')]")).click(); //x-path by ID
		System.out.println("Test case5 Pass: GOTO Registration Form");
		
		driver.findElement(By.xpath("//select[@name='saluation']")).sendKeys("Miss");
		System.out.println("Test case6 Pass: Select Attribute Value");	
		
		driver.findElement(By.xpath("//input[@name='CFIRST_NAME']")).sendKeys("Aarti");
		System.out.println("Test case7 Pass: Adding Name");
		
		driver.findElement(By.xpath("//input[@name='CMIDDLE_NAME']")).sendKeys("Sanjay");
		System.out.println("Test case8 Pass:Adding middle Name");
		
		driver.findElement(By.xpath("//input[@name='CLAST_NAME']")).sendKeys("Shelar");
		System.out.println("Test case9 Pass: Adding Last Name");	
		
		driver.findElement(By.xpath("//input[@name='CEMAIL']")).sendKeys("aartidatir05@gmail.com");
		System.out.println("Test case10 Pass:Adding EmailID");	
		
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("ShelarAarti05");
		System.out.println("Test case11 Pass:Adding Password");	
		
		driver.findElement(By.xpath("//input[@name='conf_password']")).sendKeys("ShelarAarti05");
		System.out.println("Test case12 Pass:Adding Confirm Password");	

		
		driver.findElement(By.xpath("//button[contains(text()='submit')]")).click(); //x-path by ID
		Thread.sleep(1000);
		
		
		System.out.println("Registration Completed");
		
		//driver.quit();  //to close webpage 
		driver.close();
		}


}
