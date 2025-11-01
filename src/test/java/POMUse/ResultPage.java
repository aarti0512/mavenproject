package POMUse;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ResultPage {
	@FindBy(xpath="//div[contains(text(),'48 matching']") private WebElement result;
	@FindBy(xpath="//div[@class='plan-card-container']") private List<WebElement>listofplanes;
	
	
	public void Resultpage(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	public void ValidateResult()
	{
		String FinalResult=result.getText().substring(0,1);
		int resultNumber=Integer.parseInt(FinalResult);
		int actualResult=listofplanes.size();
		System.out.println("Result Number:"+resultNumber);
		System.out.println("Actual List:"+actualResult);
		if(resultNumber==actualResult)
		{
			System.out.println("Test Case Pass");
		}
		else
		{
			System.out.println("Test Case Fail");
		}
	}
}
