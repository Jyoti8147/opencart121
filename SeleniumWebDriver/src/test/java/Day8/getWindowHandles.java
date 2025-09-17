package Day8;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class getWindowHandles {
         public static void main (String args[]) {
        	 WebDriver driver =new ChromeDriver();
        	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        	 
        	 driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        	 driver.manage().window().maximize();
        	 
        	 driver.findElement(By.xpath("//a[normalize-space()='OrangeHRM, Inc']")).click();
        	Set<String> WindowIDs=driver.getWindowHandles();
        	
        	//Approach 1
        	/*
        	List<String> WindsList=new ArrayList(WindowIDs);        	 
        	
        	String parentID=WindsList.get(0);
        	String ChildID=WindsList.get(1);
        	
        	//Switch to child window
        	driver.switchTo().window(ChildID);
        	System.out.println(driver.getTitle());
        	
        	//Switch to Parent window
        	driver.switchTo().window(parentID);
        	System.out.println(driver.getTitle());
        	*/
        	
        	//Approach 2
        	for(String wind:WindowIDs) {
        		String title=driver.switchTo().window(wind).getTitle();
        		System.out.println(title);
        		if(title.equals("Human Resources Management Software | OrangeHRM HR Software") || title.equals("OrangeHRM"))
        		{
        		     //System.out.println(driver.getCurrentUrl());
        			driver.close();
        		}
        	}
        	
         }
}
