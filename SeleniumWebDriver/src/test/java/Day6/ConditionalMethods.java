package Day6;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ConditionalMethods {
	public static void main(String args[]) {
		WebDriver Driver= new ChromeDriver();
		Driver.manage().window().maximize();
		
		Driver.get("https://demo.nopcommerce.com/register?returnUrl=%2F");
	//WebElement logo=Driver.findElement(By.xpath("//img[@alt=\"nopCommerce demo store\"]"));
	//System.out.println(logo.isDisplayed());
	
	//boolean LogoStatus =Driver.findElement(By.xpath("//img[@alt=\"nopCommerce demo store\"]")).isDisplayed();
    //System.out.println(LogoStatus);
    
    //boolean Status =Driver.findElement(By.xpath("//input[@id='small-searchterms']")).isEnabled();
    //System.out.println(Status);
      
		//System.out.println("Before selecting radio button");
		WebElement male_rd= Driver.findElement(By.xpath("//input[@id='gender-male']"));
		WebElement female_rd= Driver.findElement(By.xpath("//input[@id=\"gender-female\"]"));
		 //System.out.println(male_rd.isSelected());//false
		// System.out.println(female_rd.isSelected());//false
				
		
		
		//System.out.println("After selecting male radio button");
		//male_rd.click();
		//System.out.println(male_rd.isSelected());//true
		//System.out.println(female_rd.isSelected());//false
		
		System.out.println("After selecting female radio button");
		female_rd.click();
		System.out.println(male_rd.isSelected());//false
		System.out.println(female_rd.isSelected());//true
		
		boolean NewsletterStatus=Driver.findElement(By.xpath("//input[@id='Newsletter']")).isSelected();
		System.out.println("Status of is sletter:" +NewsletterStatus);
    
	} 

}
