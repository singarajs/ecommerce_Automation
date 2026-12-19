package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import testBase.BaseClass;

public class RegisterPage extends BaseClass{
	
	public RegisterPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(name="firstname")
	WebElement txtfirstName;
	
	
	@FindBy(name="lastname")
	WebElement txtlastName;
		
	@FindBy(name="email")
	WebElement txtemail;
	
	@FindBy(name="telephone")
	WebElement txttelePhone;
	
	
	@FindBy(name="password")
	WebElement txtpassword;
	
	@FindBy(name="confirm")
	WebElement txtconfirmPwd;
	
	@FindBy(name="agree")
	WebElement cheakBoxPolicy;
	
	
	@FindBy(xpath="//*[@type=\"submit\"]")
	WebElement btnContinue;
	
	@FindBy(xpath="//*[@id=\"content\"]/h1")
	WebElement msgConfirm;
	
	
	public void setFname(String fname)
	{
		txtfirstName.sendKeys(fname);
	
	}
	
	public void setLname(String lname)
	{
		txtlastName.sendKeys(lname);
	}
	
	public void setMail(String mail)
	{
		txtemail.sendKeys(mail);
	}
	
	public void telPhone(String Phone)
	{
		txttelePhone.sendKeys(Phone);
		
	}
	
	public void pwd(String pass) {
		txtpassword.sendKeys(pass);
		
	}
	
	public void cpwd(String CfmPass)
	{
		txtconfirmPwd.sendKeys(CfmPass);
	}
	
	public void policyBox()
	{
		cheakBoxPolicy.click();
	}
	
	public void ctnBtn()
	{
		btnContinue.click();
	}
	
	
	public String getConfirmMsg()
	{
		try {
			return (msgConfirm.getText());
			
		} catch (Exception e) {
			// TODO: handle exception
		
		return e.getMessage();
	}
	}
	
	
	

}
