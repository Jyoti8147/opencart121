package Day1;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;

/*
 1) Launch Browser(Chrome)
 2) Open URL https://demo.opencart.com/
 3) Validate title should be  "Your Store"
 4) Close Browser
*/
public class Selenium {
  
	public static void main(String[] args) {
		//1) Launch Browser(Chrome)
		WebDriver Driver = new ChromeDriver();
		
		// 2) use any url Open URL https://demo.opencart.com/
		Driver.get("https://www.amazon.in/");
		
		
		// 3) Validate title should be  "Your Store"
		 
	 String	act_title =Driver.getTitle();
	 if(act_title.equals("Online Shopping site in India: Shop Online for Mobiles, Books, Watches, Shoes and More - Amazon.in")){
		 System.out.println("Test case passed....");
	 }
	 else {	

		System.out.println("Test case failed....");
	}
	 //Driver.close();
      Driver.quit();
	}
	
}
