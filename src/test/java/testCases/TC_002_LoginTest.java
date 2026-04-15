package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC_002_LoginTest extends BaseClass

{
	
	
	@Test 
	public void accountLogin()
	{
		logger.info("------TestCase Started------------");
		try {
		
	HomePage hp=new HomePage(driver);
	hp.clickMyAccount();
	hp.clickLogin();
	
	LoginPage lp=new LoginPage(driver);
	
	lp.enterEmail(prop.getProperty("email"));
	lp.enterPassword(prop.getProperty("password"));
	lp.clickLogin();
	Thread.sleep(5000);
	MyAccountPage macc=new MyAccountPage(driver);
	
	boolean targetpage=macc.isMyAccountExist();
	Assert.assertEquals(targetpage, true);
		}
		catch(Exception e)
		{
			Assert.fail();
			
		}
		logger.info("-------TestCase ended----------");
	
	}
	
	

}
