package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.Myaccountpage;
import pageObjects.loginPage;
import testBase.BaseClass;

public class TC_002_loginTest extends BaseClass{
	
   @Test(groups={"sanity","master"})
	public void verifylogin()
	{
		logger.info("--test execution started");
		
		try {
		HomePage hp=new HomePage(driver);
		loginPage lp=new loginPage(driver);
		Myaccountpage macp=new Myaccountpage(driver);
		
		hp.clickLogin();
		
		lp.setmail("ass56.56@gmail.com");
		lp.setPassword("ass56.56@gmail.com ");
		
		lp.clklogin();
		
		boolean targetpage=macp.ismyaccpageexiste();
		Assert.assertTrue(targetpage);
		}
		catch(Exception e)
		{
			Assert.assertTrue(false);
		}
		logger.info("--test execution done--");
	}
	
	
	
	
	
	

}
