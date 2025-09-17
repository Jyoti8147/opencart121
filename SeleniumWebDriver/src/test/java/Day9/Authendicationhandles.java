package Day9;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Authendicationhandles {
	  public static void main(String args[]) {
		  WebDriver Driver=new ChromeDriver();
		  
		  //Driver.get("https://the-internet.herokuapp.com/basic_auth");
		  
		  Driver.get("https://admin:admin@the-internet.herokuapp.com/basic_auth");
	  }

}
