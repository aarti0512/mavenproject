package POMUse;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class coverfoxHomePage {
	@FindBy(xpath="//div[text()='Male']") private WebElement gender;
	public coverfoxHomePage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	public void ClickongenderButton()
	{
		gender.click();
	}
}
