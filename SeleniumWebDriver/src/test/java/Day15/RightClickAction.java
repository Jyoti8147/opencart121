package Day15;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class RightClickAction {

	public static void main(String[] args) throws InterruptedException {
	 WebDriver driver=new ChromeDriver();
	  
	 driver.get("https://swisnl.github.io/jQuery-contextMenu/demo.html");
	 driver.manage().window().maximize();
	 
	   WebElement button=driver.findElement(By.xpath("//p//span"));
	  
	   Actions act=new Actions(driver);
	   act.contextClick(button).perform();
	   
	  driver.findElement(By.xpath("//ul/li[4]/span")).click();
	   Thread.sleep(3000);
	   
	    driver.switchTo().alert().accept();
	   
	}

}
