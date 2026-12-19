package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import testBase.BaseClass;

public class LoginPage2 extends BaseClass {


	public LoginPage2(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}


	@FindBy(name="email")
	WebElement emailBox;

	@FindBy(name="password")
	WebElement passBox;

	@FindBy(xpath="//input[@value=\"Login\"]")
	WebElement loginBtn;

	@FindBy(xpath="//div[@id=\"content\"]//h2")
	WebElement loginmsg;

	@FindBy(xpath="//a[@class='list-group-item'][normalize-space()='Logout']")
	WebElement logout;



	public void emailTxt(String userName)
	{
		emailBox.sendKeys(userName);

	}

	public void passTxt(String pass)
	{
		passBox.sendKeys(pass);
	}


	public void loginBtn()
	{
		loginBtn.click();
	}

	public String LoginMsg()
	{
		try {
			return (loginmsg.getText());
		}
		catch(Exception e) {
			return(e.getMessage());
		}


	}
	
	public void logoutBtn()
	{
		logout.click();
	}




}
