package testCases;




import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.accRegistrationPage;
import testBase.BaseClass;


public class TC_001_AccountRegistrationTest extends BaseClass {
	
	
	
	
	
	@Test(groups={"regression","master"})
	public void verify_acc_registration()
	{
	logger.info("--starting tc-1");
		
		try {
		HomePage hp=new HomePage(driver);
		accRegistrationPage arp=new accRegistrationPage(driver);
		
		
		hp.clickregister();
		
		logger.info("--clickedregisterpage");
		
		logger.info("--providing customer details--");
		arp.setFirstName(randomString().toUpperCase());
		
		
		arp.setLastName(randomString().toUpperCase());
		arp.setEmail(randomString()+"@gmail.com");
		arp.setTelephone(randomNumber());
		String pwd=randomalphanumeric();
		arp.setPassword(pwd);
		arp.setcPassword(pwd);
		arp.acceptPolicy();
		arp.clkcontinue();
		
		
		logger.info("--validating expected message--");
		String cmsg=arp.getconfirmationmsg();
	if(cmsg.equals("Your Account Has Been Created!"))
	{
		Assert.assertTrue(true);
	}
	else
	{
		logger.error("test failed");
		logger.debug("debug-logs");
		Assert.assertTrue(false);
	}
		
	}
		catch(Exception e)
		{
			
			Assert.fail();
		}
		
	}
	
	
	

}
