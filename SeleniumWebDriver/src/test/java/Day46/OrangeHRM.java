package Day46;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class OrangeHRM {
	
	WebDriver Driver;
	
	@BeforeClass
	void Setup() throws InterruptedException
	{
		Driver=new ChromeDriver();
		Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Driver.manage().window().maximize();
		Thread.sleep(3000);
		
	}
	@Test(priority=1)
	void TestLogo() {
	boolean	Status=Driver.findElement(By.xpath("//img[@alt='company-branding']")).isDisplayed();
		Assert.assertEquals(Status,true);
	}
	@Test(priority=2)
	void TestAppUrl()
	{
		Assert.assertEquals(Driver.getCurrentUrl(), "https://opensource-demo.orangehrmlive.com/");
	}
	@Test(priority=3,dependsOnMethods= {"TestAppUrl"})
	void TetsHomePageTitle()
	{
		Assert.assertEquals(Driver.getTitle(),"OrangeHRM");
	}
	@AfterClass()
	void tearDown()
	{
		Driver.quit();
	}
	
}
