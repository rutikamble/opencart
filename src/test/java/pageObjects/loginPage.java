package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class loginPage extends BasePage {

	public loginPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	
	
	



	//locators
	@FindBy(xpath="//*[@id='input-email']") WebElement mail;
	@FindBy(xpath="//*[@id='input-password']") WebElement pwd;
	@FindBy(xpath="//*[@type='submit']") WebElement btnlogin;
	
	
	//actions
	public void setmail(String email)
	{
		mail.sendKeys(email);
	}
	public void setPassword(String pass)
	{
		pwd.sendKeys(pass);
	}
	public void clklogin()
	{
		btnlogin.click();
	}

}
