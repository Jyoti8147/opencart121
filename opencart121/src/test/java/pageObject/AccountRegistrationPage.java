package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends Basepage{
	
	public AccountRegistrationPage(WebDriver driver)
	{
		super(driver);
	}
	@FindBy(xpath="//input[@id='input-firstname'])")
	WebElement txtFirstname; 
	
	@FindBy(xpath="//input[@id='input-lastname'])")
	WebElement txtLastname;
	
	@FindBy(xpath="//input[@id='input-email'])")
	WebElement txtEmail;
	
	@FindBy(xpath="//input[@id='input-telephone'])")
	WebElement txtTelephone;
	
	@FindBy(xpath="//input[@id='input-password'])")
	WebElement txtpassword;
	
	@FindBy(xpath="//input[@id='input-confirm'])")
	WebElement txtConformpassword;
	
	@FindBy(xpath="//input[@name='agree'])")
	WebElement chkdPolicy;
	
	@FindBy(xpath="//input[@value='Continue'])")
	WebElement btncontinue;
	
	@FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!'])")
	WebElement msgConfimation;

	public String setPassword;

	private WebElement msgConformation;
	
	
	public void setFirstName(String fname)
	{
		txtFirstname.sendKeys(fname);
	}
	public void setLastName(String lname)
	{
		txtLastname.sendKeys(lname);
	}
	public void setEmail(String email)
	{
		txtEmail.sendKeys(email);
	}
	public void setTelephone(String tel)
	{
		txtTelephone.sendKeys(tel);
	}
	public void setPassword(String pwd)
	{
		txtpassword.sendKeys(pwd);
	}
	public void setConfirmPassword(String pwd)
	{
		txtConformpassword.sendKeys(pwd);
	}
	public void setPrivacyPolicy() {
		chkdPolicy.click();
	
	}
	public void clickContinue() {
		btncontinue.click();
	}
}

public String getConformationMsg()
{
	try {
		return(msgConformation.getText());
	}catch(Exception e) {
		return (e.getMessage());
	}
}