package testCases;

import static org.testng.Assert.fail;

import org.testng.Assert;
import org.testng.annotations.Test;

import jdk.internal.org.jline.utils.Log;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.LoginPage2;
import testBase.BaseClass;

public class TS002_TestDemo extends BaseClass{

	@Test
	public void verifyLogin()
	{
		HomePage hp=new HomePage(driver);
		hp.myAccount();

		hp.Login();


		LoginPage2 lp=new LoginPage2(driver);

		lp.emailTxt(p.getProperty("username"));

		lp.passTxt(p.getProperty("password"));

		lp.loginBtn();

		logger.info("******** validation valid credentials************");

		String msg=lp.LoginMsg();
		System.out.println(msg);
		if(msg.equals("My Account"))
		{
			Assert.assertTrue(true);
			lp.logoutBtn();
		}
		else
		{
			Assert.fail();
		}


	}

}
