package Day11;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropDown {

	public static void main(String[] args) {
		WebDriver driver =new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		WebElement selectdrpEle=driver.findElement(By.xpath("//select[@id='country']"));
        Select DrpCountry=new Select(selectdrpEle);
        
        //DrpCountry.selectByVisibleText("Japan");
        //DrpCountry.selectByValue("china");
        //DrpCountry.selectByIndex(8);
        
        
      //Capture total number of Dropdown
       List<WebElement>Options =DrpCountry.getOptions();
       System.out.println("Total number of Options present is the Dropdown:" +Options.size());
       
       /*printing the capture element
       for(int i=0; i<Options.size(); i++) {
    	   System.out.println(Options.get(i).getText());
       }*/
       for(WebElement Op:Options) {
    	   System.out.println(Op.getText());
       }
        
	}

}
