package Day1;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.WebDriver;

/*
 1) Launch Browser(Chrome)
 2) Open URL https://demo.nopcommerce.com/
 3) Validate title should be  "nopCommerce demo store"
 4) Close Browser
*/
public class Pratice{
  
	public static void main(String[] args) {
		//1) Launch Browser(Chrome)
		//WebDriver Driver = new EdgeDriver();
		WebDriver Driver = new FirefoxDriver();
		
		
		// 2) use any Open URL https://demo.nopcommerce.com/
		Driver.get("https://demo.nopcommerce.com/");
		
		
		// 3) Validate title should be  "nopCommerce demo store"
		 
	 String	act_title =Driver.getTitle();
	 if(act_title.equals("nopCommerce demo store. Home page title")){
		 System.out.println("Test case passed....");
	 }
	 else {	

		System.out.println("Test case failed....");
	}
	 //Driver.close();
      //Driver.quit();
	}
	
}