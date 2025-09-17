package Day3;

import java.sql.Driver;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Test1 {
       public static void main(String[] args) {
           WebDriver driver = new ChromeDriver();
    	  driver.get("https://www.demoblaze.com/");
    	  driver.manage().window().maximize();
    	  
    	  //List<WebElement> links =driver.findElements(By.tagName("a"));
    	  //System.out.println("Total number of links:" +links.size());
    	  
    	  //List<WebElement> Images= driver.findElements(By.tagName("img"));
    	  //System.out.println("Total number of Images:" +Images.size());
    	  
    	  driver.findElement(By.linkText("Contact")).click();
    	  
    	  //driver.findElement(By.partialLinkText("sung")).click();
       }
}
