package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import testBase.BaseClass;

public class LoginPage extends BaseClass {
	
	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(name="email")
	WebElement txtemailBox;
	
	@FindBy(name="password")
	WebElement txtpassBox;
	
	@FindBy(xpath="//input[@value='Login']")
	WebElement loginBtn;
	
//	@FindBy(xpath="//div[@id=\"content\"]//h2")
//	WebElement loginMsg;
	
//	@FindBy(xpath="//a[@class='list-group-item'][normalize-space()='Logout']")
//	WebElement logoutBtn;
//	
	
	public void usernameBox(String userName)
	{
		txtemailBox.sendKeys(userName);
	}
	
	public void passwordBox(String userPass)
	{
		txtpassBox.sendKeys(userPass);
	}
	
	public void logInBtn()
	{
		loginBtn.click();
	}
	
//	public String loginPageMsg()
//	{
//		try
//		{
//			return (loginMsg.getText());
//		}
//		catch(Exception e)
//		{
//			return e.getMessage();
//		}
//	}
//	
//	public void logOut()
//	{
//		logoutBtn.click();
//	}

}
