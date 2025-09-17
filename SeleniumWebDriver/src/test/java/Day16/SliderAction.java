package Day16;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SliderAction {

	public static void main(String[] args) {
      WebDriver driver=new ChromeDriver();
      
      driver.get("https://www.jqueryscript.net/demo/Price-Range-Slider-jQuery-UI/");
      driver.manage().window().maximize();
      
      Actions act=new Actions(driver);
      
      WebElement min_Slider=driver.findElement(By.xpath("//span[1]"));
      System.out.println("Default maximum Size of Silder" +min_Slider.getLocation());//59, 250
      act.dragAndDropBy(min_Slider, 80, 256).perform();
      System.out.println("After increased maximum Size of Silder" +min_Slider.getLocation());//142, 250
      
      
      WebElement max_Slider=driver.findElement(By.xpath("//span[2]"));
      System.out.println("Default maximum Size of Silder" +max_Slider.getLocation());//545, 250
      act.dragAndDropBy(max_Slider, -45, 256).perform();
      System.out.println("After increased maximum Size of Silder" +max_Slider.getLocation());//501, 250

	}

}
