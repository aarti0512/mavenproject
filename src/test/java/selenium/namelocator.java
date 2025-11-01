package selenium;

	//not completed
	

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;

	public class namelocator {

		public static void main(String[] args) throws InterruptedException {
			// TODO Auto-generated method stub
			WebDriver driver=new ChromeDriver();
			driver.get("https://www.kktravels.com");
			driver.manage().window().maximize();
			String actualTitle=driver.getTitle();
			System.out.println(actualTitle);
			
			driver.findElement(By.id("flu")).click();
			driver.findElement(By.name("CEMAIL")).sendKeys("aartidatir05@gmail.com");
			
			Thread.sleep(3000);
			driver.close();
		}
		

	}


