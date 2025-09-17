package Day15;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Mousehover {

	public static void main(String[] args)  {
    WebDriver driver=new ChromeDriver();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    
    
    driver.get("https://www.flipkart.com/");
    driver.manage().window().maximize();
  
    
    WebElement Hoverfashion=driver.findElement(By.xpath("//div[@aria-label='Fashion']//div//span[@class='_27h2j1']"));
    WebElement Hover=driver.findElement(By.xpath("//div[@class='_16rZTH']//a[2]"));
    //WebElement HoverWomen=driver.findElement(By.xpath("//a[normalize-space()='Women Ethnic']"));
    
    Actions act=new Actions(driver);
    act.moveToElement(Hoverfashion).moveToElement(Hover).click().perform();
    //act.moveToElement(Hoverfashion).moveToElement(HoverWomen).click().build().perform();
    
   
    }

}


