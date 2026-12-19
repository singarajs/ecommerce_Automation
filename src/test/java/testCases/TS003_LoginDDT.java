package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TS003_LoginDDT extends BaseClass{


	@Test(dataProvider ="LoginData",dataProviderClass = DataProviders.class,groups= {"Sanity","Master"})
	public void Verify_LoginDDT(String username, String pass, String exp)
	{

		HomePage hp=new HomePage(driver);
		hp.myAccount();

		hp.Login();

		LoginPage lp=new LoginPage(driver);
		lp.usernameBox(username);
		lp.passwordBox(pass);
		lp.logInBtn();

		/*Data is valid - login success test pass logout
		 Data is valid -- login failed -test fail

		 Data is invalid login success test fail logout
		 Data is invalid login failed test pass
		 */
		MyAccountPage acc=new MyAccountPage(driver);

		if(exp.equalsIgnoreCase("valid"))

		{
			if(acc.myAccountPageExists())
			{
				acc.logOut();
				Assert.assertTrue(true);
			}
			else
			{
				Assert.fail();
			}

			if(exp.equalsIgnoreCase("invalid"))
			{
				if(acc.myAccountPageExists())
				{
					acc.logOut();
					Assert.fail();
				}
				else
				{
					Assert.assertTrue(true);
				}
			}


		}










	}

}
