package POMUse;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CoverFoxHealthPage {
	@FindBy(className = "next-btn") private WebElement nextButton;
	@FindBy(className = "title") private WebElement title;
	public CoverFoxHealthPage(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	public void ReadTitle()
	{
		System.out.println(title.getText());
	}
	public void ClickonNextButton()
	{
		nextButton.click();
	}

}
