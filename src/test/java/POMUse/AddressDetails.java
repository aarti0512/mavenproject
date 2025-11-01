package POMUse;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddressDetails {
	@FindBy(className = "mp-input-text") private WebElement pincode;
	@FindBy(id="want-expert") private WebElement mobileNumber;
	@FindBy(className = "next-btn") private WebElement continueButton;
	public AddressDetails(WebDriver Driver)
	{
		PageFactory.initElements(Driver,this);
	}
	public void enteringpincode(String pincode1)
	{
		pincode.sendKeys(pincode1);
	}
	public void EnteringMobileNumber(String mblnum)
	{
		mobileNumber.sendKeys(mblnum);
	}
	public void ClickonContinueButton()
	{
		continueButton.click();
	}
}
