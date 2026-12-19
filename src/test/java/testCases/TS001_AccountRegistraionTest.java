package testCases;

import java.lang.System.Logger;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.RegisterPage;
import testBase.BaseClass;


public class TS001_AccountRegistraionTest extends BaseClass {
	@Test(groups = {"Regression","Master"})
	public void verify_account_registraion()
	{

		logger.info("***** Starting T001_AccountRegistraionTest*******");

		try {
			HomePage hp=new HomePage(driver);
			hp.myAccount();

			logger.info("***** Clicked on my account**********");
			hp.Register();

			logger.info("***** Clicked on my Register**********");

			RegisterPage rp=new RegisterPage(driver);


			logger.info("***** Enter all the fileds Data on my Register**********");
			rp.setFname(randomString());
			//rp.setFname("demotest");

			rp.setLname(randomString());
			
			String Mail=randomString()+"@gmail.com";
			System.out.println(Mail);

			rp.setMail(Mail);
			
			rp.telPhone(randomNumber());

			String password=randomString()+randomNumber();
			System.out.println(password);
			rp.pwd(password);
			rp.cpwd(password);

			rp.policyBox();

			rp.ctnBtn();


			logger.info("***** Clicked on Continue Btn **********");
			String msg=rp.getConfirmMsg();

			//Assert.assertEquals(msg, "Your Account Has Been Created!");

			if(msg.equals("Your Account Has Been Created!"))
			{
				Assert.assertTrue(true);
			}
			else
			{
				logger.error("Test Failed");
				logger.debug("Debug Log");
				Assert.assertTrue(false);
			}
		}

		catch(Exception e)
		{

			Assert.fail();
		}
		logger.info("****** TS001 is completed*******");
	}







}
