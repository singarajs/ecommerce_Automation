package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import testBase.BaseClass;

public class MyAccountPage extends BaseClass {

	public MyAccountPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath="//div[@id=\"content\"]//h2")
	WebElement loginMsg;
	
	@FindBy(xpath="//a[@class='list-group-item'][normalize-space()='Logout']")
	WebElement logoutBtn;
	
	
	
	
	public String loginPageMsg()
	{
		try
		{
			return (loginMsg.getText());
		}
		catch(Exception e)
		{
			return e.getMessage();
		}
	}
	
	public boolean myAccountPageExists()
	{
		try {
		return(loginMsg.isDisplayed());
		}
		catch(Exception e)
		{
			return false;
		}
	}
	
	
	
	public void logOut()
	{
		logoutBtn.click();
	}

}
