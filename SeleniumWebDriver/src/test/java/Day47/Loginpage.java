package Day47;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Loginpage {
	
	WebDriver driver;
	
	Loginpage(WebDriver driver)
	{
		this.driver=driver;
	}

      By txt_Username_loc=(By.xpath("//input[@placeholder='Username']"));
      By txt_Password_loc=(By.xpath("//input[@placeholder='Password']"));
      By txt_login_loc=(By.xpath("//button[normalize-space()='Login']"));

      public void Setusername(String user)
      {
    	  driver.findElement(txt_Username_loc).sendKeys(user);
      }
      public void Setpassword(String pwd)
      {
    	  driver.findElement(txt_Password_loc).sendKeys(pwd);
      }
      public void clicklogin()
      {
    	  driver.findElement(txt_login_loc).click();
      }
}
