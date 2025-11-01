package POMUse;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class MemberDetailsPage {
	@FindBy(xpath="Age-You") private WebElement ageDropDown;
	@FindBy(className = "next-btn")private WebElement nextButton;
	public MemberDetailsPage(WebDriver Driver)
	{
		PageFactory.initElements(Driver,this);
	}
	public void selectAge(String age)
	{
		Select s=new Select(ageDropDown);
		s.selectByValue(age+"y");
	}
	public void clickingonNextButton()
	{
		nextButton.click();
	}
	
	

}
