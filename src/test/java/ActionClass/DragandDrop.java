package ActionClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragandDrop {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://vinothqaacademy.com/mouse-event/");
		driver.manage().window().maximize();
		Actions action=new Actions(driver);
		
		WebElement source = driver.findElement(By.id("draggableElement"));
		WebElement dest = driver.findElement(By.id("droppableElement"));
		
		action.dragAndDrop(source, dest).perform();
		
		
	}

}
