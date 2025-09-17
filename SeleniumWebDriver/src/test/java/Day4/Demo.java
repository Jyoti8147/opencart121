package Day4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo {
    public static void main(String args[]) {
    	
    	WebDriver driver = new ChromeDriver();
    	driver.get("https://www.amazon.in/");
    	driver.manage().window().maximize();
    	
    	//xpath with single attribute
    	//driver.findElement(By.xpath("//input[@placeholder='Search Amazon.in']")).sendKeys("Laptops");
    	
    	//xpath with multiple attribute
    	//driver.findElement(By.xpath("//input[@placeholder='Search Amazon.in'][@name='field-keywords']")).sendKeys("Gowns");
    	
    	       //xpath with 'and' 'or' attribute
    	      //driver.findElement(By.xpath("//input[@placeholder='Search Amazon.in' and @role='searchbox']")).sendKeys("pants for men");
    	    //driver.findElement(By.xpath("//input[@placeholder='Search Amazon.in' or @role='sear']")).sendKeys("pants for women");
    	
    	      //xpath with inner text() 
    	   // driver.findElement(By.xpath("//*[text()='MX Player']")).click();
    	     
    	//boolean Displaystatus =driver.findElement(By.xpath("//a[text() ='Mobiles']")).isDisplayed();
    	//System.out.println(Displaystatus);
    	 
    	//String Vlaue =driver.findElement(By.xpath("//span[@id='glow-ingress-line2']")).getText();
    	//System.out.println(Vlaue);
    	   
    	 //xpath with contains()   
    	//driver.findElement(By.xpath("//input[contains(@placeholder, 'Sea')]")).sendKeys("T-shirts");
    	
    	 //xpath with Starts-with()   
    	driver.findElement(By.xpath("//input[starts-with(@placeholder, 'Sea')]")).sendKeys("T-shirts");
    	
    	//xpath with chained() 
    	driver.findElement(By.xpath(null));
    }
}
