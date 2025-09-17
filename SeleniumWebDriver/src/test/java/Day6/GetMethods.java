package Day6;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetMethods {
	
	   public static void main(String args[]) throws InterruptedException {
		   WebDriver driver = new ChromeDriver();
		   
		   //get(url)---open the url on the browser
		   //driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		   //Thread.sleep(5500);
		   
		   //getTitle()--returns title of the page 
		   //System.out.println(driver.getTitle());
		   
		   //getCurrenturl()-- returns the current url of the page
		  // System.out.println(driver.getCurrentUrl());
		   
		   //getpageSource()--returns the source code of the page
		  //System.out.println(driver.getPageSource());
		  
		   //getWindowhandle()---returns the ID of the single browser window
		  // String valueid=driver.getWindowHandle();
		  // System.out.println(valueid); //91C1D8D60DDBB07C270061659575DDB2
		                                //58CEE4A31CE14087D492D7BF0B61469D
		   
		   
		 //getWindowhandles()---returns the ID's of the multiple browser window
		   //driver.findElement(By.linkText("OrangeHRM, Inc")).click();
		   //Set<String> Windowids= driver.getWindowHandles();
          // System.out.println(Windowids);   
		   
		   
		 //get(url)---open the url on the browser
		    driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		    Thread.sleep(5500);
		    
		    driver.findElement(By.linkText("OrangeHRM, Inc")).click();
		    Thread.sleep(5500);
		    //driver.close();
		    driver.quit();
		    
		   
		   }

}



