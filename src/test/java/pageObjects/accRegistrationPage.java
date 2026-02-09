package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class accRegistrationPage extends BasePage {

	public accRegistrationPage(WebDriver driver) {
		super(driver);
		
	}
	
	//locator
	@FindBy(xpath="//input[@name='firstname']") WebElement Firstname;
	@FindBy(xpath="//input[@id='input-lastname']") WebElement Lastname;
	@FindBy(xpath="//input[@id='input-email']") WebElement email;
	@FindBy(xpath="//input[@id='input-telephone']") WebElement telephone;
	@FindBy(xpath="//input[@id='input-password']") WebElement password;
	@FindBy(xpath="//input[@id='input-confirm']") WebElement passwordconfirm;
	@FindBy(xpath="//input[@name='agree']") WebElement chkpolicy;
	@FindBy(xpath="//input[@value='Continue']") WebElement btncontinue;
	
	@FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']") WebElement confirmmsg;
	
	
	//actions
	public void setFirstName(String fname)
	{
		Firstname.sendKeys(fname);
	}
	public void setLastName(String lname)
	{
		Lastname.sendKeys(lname);
	}
	public void setEmail(String mail)
	{
		email.sendKeys(mail);
	}
	public void setTelephone(String telep)
	{
		telephone.sendKeys(telep);
	}
	public void setPassword(String pwd)
	{
		password.sendKeys(pwd);
	}
	public void setcPassword(String cpwd)
	{
		passwordconfirm.sendKeys(cpwd);
	}
	public void acceptPolicy()
	{
		chkpolicy.click();
	}
	public void clkcontinue()
	{
		btncontinue.click();
	}
	
	public String getconfirmationmsg()
	{
		try {
		return confirmmsg.getText();
		}
		catch(Exception e)
		{
			return e.getMessage();
		}
		
		
	}

}
