package Day9;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handlesalerts {

	public static void main(String[] args) throws InterruptedException {
		WebDriver Driver=new ChromeDriver();
		
		Driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		Driver.manage().window().maximize();
		
		//1) normal Alerts Popups
		/*Driver.findElement(By.xpath("//button[normalize-space()='Click for JS Alert']")).click();
		Thread.sleep(5000);
		
		Alert myalert =Driver.switchTo().alert();
		System.out.println(myalert.getText());
		myalert.accept();
		}*/
		
		//2)conforming alert ok and cancel
		/*Driver.findElement(By.xpath("//button[normalize-space()='Click for JS Confirm']")).click();
		Thread.sleep(5000);
		//Driver.switchTo().alert().accept();
		Driver.switchTo().alert().dismiss();
		*/
		
		//3)prompt alert input box
		Driver.findElement(By.xpath("//button[normalize-space()='Click for JS Prompt']")).click();
		Thread.sleep(5000);
		Alert myalert=Driver.switchTo().alert();
		myalert.sendKeys("Welcome");
		myalert.accept();
		
	}
}
