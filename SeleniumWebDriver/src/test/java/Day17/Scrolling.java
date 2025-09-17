package Day17;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scrolling {

	public static void main(String[] args) {
     WebDriver Driver=new ChromeDriver();
     
     Driver.get("https://demo.opencart.com/");
     Driver.manage().window().maximize();
     
     JavascriptExecutor js=(JavascriptExecutor)Driver;
     
     js.executeScript("window.scrollBy(0,1300)","");
     System.out.println(js.executeScript("Return window.pageYOffset;"));
     
	}

}
