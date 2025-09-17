package Day7;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Implictwait {
	public static void main (String [] args) throws InterruptedException { 
		WebDriver driver =new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(7));
		
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		//Thread.sleep(5500);

		driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
		
		//driver.close();
		
		
	}

}
