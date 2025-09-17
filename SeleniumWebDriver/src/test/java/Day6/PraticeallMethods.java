package Day6;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PraticeallMethods {
	public static void main(String[] args) throws InterruptedException {
		
		 WebDriver Driver = new ChromeDriver();
		 Driver.manage().window().maximize();
		 
		 Driver.get("https://testautomationpractice.blogspot.com/");
		 Thread.sleep(6500);
		 
		 System.out.println(Driver.getTitle());
		 System.out.println(Driver.getCurrentUrl());
		 
		 
		// System.out.println(Driver.getPageSource());
		 
		 
		 //String HandleID=Driver.getWindowHandle();
		 //System.out.println("Handle ID is:"+HandleID);
		 
		 Driver.findElement(By.linkText("Online Trainings")).click();
		Set<String> ValueId =Driver.getWindowHandles();
		
		 System.out.println("Windows Handles ID is:"+ValueId);
		
		 
		 
		
		 
	}
}
