package Day18;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FullPageScreenshot {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		
		/*1)full page Screenshot
		TakesScreenshot ts=(TakesScreenshot)driver;
		
		File sourcefile=ts.getScreenshotAs(OutputType.FILE);
		
		File targetfile=new File(System.getProperty("user.dir")+"\\Screenshots\\Fullpage.png");
		
		sourcefile.renameTo(targetfile);//copy source file to target file*/
		
		//2)capture the screenshot for particular section 
		 WebElement bikeprd=driver.findElement(By.xpath("//div[@id='CardInstanceu0pjP4X0hNSGTqNCKozgnw']//img[@alt='Daily essentials']"));
		 File sourcefile=bikeprd.getScreenshotAs(OutputType.FILE);
		 File targetfile=new File(System.getProperty("user.dir")+"\\Screenshots\\bikeprd.png");
		 sourcefile.renameTo(targetfile);
		 
		 /*
		 WebElement logo=driver.findElement(By.xpath("//a[@id='nav-logo-sprites']"));
		 File sourcefile=logo.getScreenshotAs(OutputType.FILE);
		 File targetfile=new File(System.getProperty("user.dir")+"\\Screenshots\\logo.png");
		 sourcefile.renameTo(targetfile);
		 */

	}

}
