package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.Myaccountpage;
import pageObjects.loginPage;
import testBase.BaseClass;
import utilities.Dataproviderc;

//login success  -logout
//login failed -

public class TC_003_datadrivenlogintest extends BaseClass{
	
	@Test(dataProvider="LoginData",dataProviderClass=Dataproviderc.class,groups="datadriven")
	public void verifyloginbdd(String email,String password,String exp)
	{
		
		
		try {
		//homepage
		HomePage hp=new HomePage(driver);
		
		hp.clickLogin();
		
		
		//loginpage
		loginPage lp=new loginPage(driver);
		lp.setmail(email);
		lp.setPassword(password);
		lp.clklogin();
		
		//MyAccount
		Myaccountpage map=new Myaccountpage(driver);
		boolean targetPage =map.ismyaccpageexiste();
		if(exp.equalsIgnoreCase("valid"))
		{
			if(targetPage==true)
			{   map.clicklogout();
				Assert.assertTrue(true);
				
			}
			else
			{
				Assert.assertTrue(false);
			}
			
		}
		if(exp.equalsIgnoreCase("Invalid"))
		{
			if(targetPage==true)
			{   map.clicklogout();
				Assert.assertTrue(false);
				
			}
			else
			{
				Assert.assertTrue(true);
			}
		}
	
		}
	catch(Exception e)
	{
		Assert.fail();
	}
	}
}
	


