package Day14;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Datepicker {

	public static void main(String[] args) {
      WebDriver Driver =new ChromeDriver();
      Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
      
      Driver.get("https://jqueryui.com/datepicker/");
      Driver.manage().window().maximize();
      
      
      Driver.switchTo().frame(0);
      String year="2021";
      String month="June";
      String date="15";
      
     // Driver.findElement(By.xpath("//input[@id='datepicker']")).sendKeys("07/07/2025");
      
      Driver.findElement(By.xpath("//input[@id='datepicker']")).click();
      
      while(true){
    	  
    	  String Currentmonth=Driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
          String CurrentYear=Driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
          
          if(Currentmonth.equals(month) && CurrentYear.equals(year) ) {
        	  break;
          }
          //Driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();
          Driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-w']")).click();
          
      }
      List<WebElement> alldates= Driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td//a"));
      for(WebElement dt:alldates) 
      {
    	  if(dt.getText().equals(date))
    	  {
    		  dt.click();
    		  break;
    		   
    	  }
      }
	}

}
