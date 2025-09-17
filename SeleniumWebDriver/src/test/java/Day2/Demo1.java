package Day2;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo1 {
	public static void main(String args[]) {
		
		WebDriver Driver = new ChromeDriver();
		Driver.get("https://www.amazon.in/");
		Driver.manage().window().maximize();
		

		    //name
		    //Driver.findElement(By.name("q")).sendKeys("laptop");				
		
		    //id
			//boolean logoDisplayedStatus	=Driver.findElement(By.id("react-native-stylesheet")).isDisplayed();
			//System.out.println(logoDisplayedStatus);
				
		    //linkTest and PartiallinkText
		//Driver.findElement(By.linkText("Mobiles")).click();
		//Driver.findElement(By.partialLinkText("iles")).click();
		
		//class
	     //List<WebElement> headerLinkes=Driver.findElements(By.className("nav-li"));
	    // System.out.println("Total number of headerlinks: "+headerLinkes.size());
		
		//Tagname
		//List<WebElement> links=Driver.findElements(By.tagName("a"));
		//System.out.println("Total number of links:"+links.size());
		
		
		//tagname
		List<WebElement> images=Driver.findElements(By.tagName("img"));
		System.out.println("Total number of Images:" +images.size());
		
		
			
	
	}

}
 