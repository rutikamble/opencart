package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Myaccountpage extends BasePage{
	
	public Myaccountpage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	//locators
	@FindBy(xpath="//h2[text()='My Account']") WebElement msgheading;
	@FindBy(xpath="//a[@class='list-group-item'][text()='Logout']") WebElement logout;
	
	public boolean ismyaccpageexiste()
	{
		try {
				msgheading.isDisplayed();
				return true;
				
	}
		catch(Exception e)
		{
			return false;
		}
	}
		public void clicklogout()
		{
			logout.click();
		}


}