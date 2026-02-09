package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage{

	
	public HomePage(WebDriver driver) {
		super(driver);
		
	}
	
	//locators
	
	@FindBy(xpath="//a[@title='My Account']") WebElement account;
	@FindBy(xpath="//a[text()='Register']") WebElement register;
	@FindBy(xpath="//a[text()='Login']") WebElement login;
	
	
	//actions
	public void clickMyacc(){
		account.click();
	}
	
	public void clickregister()
	{    account.click();
		register.click();
	}
	
	public void clickLogin()
	{
		account.click();
		login.click();
	}

}
