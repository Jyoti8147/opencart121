package Day10;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleFrames {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	
		driver.get("https://ui.vision/demo/webtest/frames/");
	    driver.manage().window().maximize();
	    
	  WebElement  Frame1=driver.findElement(By.xpath("//frame[@src='frame_1.html']"));
	  driver.switchTo().frame(Frame1);
	    
	    driver.findElement(By.xpath("//input[@name='mytext1']")).sendKeys("Welcome");
	    
	    driver.switchTo().defaultContent();
	    
	    //Frame2
	   WebElement Frame2= driver.findElement(By.xpath("//frame[@src='frame_2.html']"));
	   driver.switchTo().frame(Frame2);
	    driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Selenium");
	    driver.switchTo().defaultContent();
	    
	    //Frame3
	   WebElement Frame3= driver.findElement(By.xpath("//frame[@src='frame_3.html']"));
	   driver.switchTo().frame(Frame3);
	    driver.findElement(By.xpath("//input[@name='mytext3']")).sendKeys("java");
	    
	    driver.switchTo().frame(0);
	  //driver.findElement(By.xpath("(//div[@class='AB7Lab Id5V1'])[2]")).click();
	   
	    
	   WebElement radiobutton= driver.findElement(By.xpath("(//div[@class='AB7Lab Id5V1'])[2]"));
	   JavascriptExecutor js=  (JavascriptExecutor)driver;
	   js.executeScript("arguments[0].click();",radiobutton);
	   driver.switchTo().defaultContent();
	   
	    //Frame5
	   WebElement Frame5=driver.findElement(By.xpath("//frame[@src='frame_5.html']"));
	   driver.switchTo().frame(Frame5);
	   driver.findElement(By.xpath("//input[@name='mytext5']")).sendKeys("Python");
	   
	   
	   
	   
	}

}
