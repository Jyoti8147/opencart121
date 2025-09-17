package Day9;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CheckboxSelection {

	public static void main(String[] args) throws InterruptedException {
		WebDriver Driver=new ChromeDriver();
		
		Driver.get("https://testautomationpractice.blogspot.com/");
		Driver.manage().window().maximize();
		
		//1)selecting Specific type of checkbox
		//Driver.findElement(By.xpath("//input[@id='sunday']")).click();
		
		//2) Select all the checkboxs
       List<WebElement> Checkboxes=(List<WebElement>) Driver.findElements(By.xpath("//input[@class='form-check-input' and  @type='checkbox']"));
        /*for(int i=0;i<Checkboxes.size();i++) {
        	Checkboxes.get(i).click();
        }
        */
       //inhanced for loop
       /*for(WebElement checkbox:Checkboxes) {
    	  checkbox.click();
       }*/
       //3) Select last three checkboxes
       /*for(int i=4;i<Checkboxes.size();i++) {
    	   Checkboxes.get(i).click();
       }*/
       
       //4)Select first three checkboxes
      /* for(int i=0;i<=2;i++) {
    	   Checkboxes.get(i).click();
       }*/
       
       
       //Unselected the Selected Checkboxes
       for(int i=0;i<=2;i++) {
    	   Checkboxes.get(i).click();
   
       }
       
       Thread.sleep(5000);
       /*for(int i=0;i<=Checkboxes.size();i++) {
    	  
    	   if(Checkboxes.get(i).isSelected()) {
    		   Checkboxes.get(i).click();
    	   }
    		   }*/
       for(int i=0;i<=Checkboxes.size();i++) {
 	  Checkboxes.get(i).click();
	   if(Checkboxes.get(i).isSelected()) {
		   Checkboxes.get(i).isSelected();
	   }
		 
      }
	}
}
