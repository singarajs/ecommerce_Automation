package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TS002_Valid_Login extends BaseClass{

	@Test(groups={"Sanity"})
	public void verifyValidLogin()
	{
		
		
		try
		{
			logger.info("*********Login with valid Credentials*********");

			
			HomePage hp=new HomePage(driver);
			hp.myAccount();
			hp.Login();

			LoginPage lp=new LoginPage(driver);
			lp.usernameBox(p.getProperty("username"));
			lp.passwordBox(p.getProperty("password"));
			lp.logInBtn();
			
			

			logger.info("*********Successfull valid Credentials validation*********");
			
			MyAccountPage ma=new MyAccountPage(driver);
			String msg=ma.loginPageMsg();
			
			if(msg.equals("My Account"))
			{
				Assert.assertTrue(true);
				ma.logOut();
			}
			else
			{
				Assert.fail();
			}
			
			
			
			
		}
		
		


		catch(Exception e)

		{
			System.out.println(e.getMessage());
			Assert.fail();
		}
		
		
		logger.info("*********Completed with valid Credentials*********");
	}
}






