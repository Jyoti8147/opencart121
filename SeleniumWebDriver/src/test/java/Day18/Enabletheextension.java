package Day18;

import java.io.File;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Enabletheextension {

	public static void main(String[] args) {
      
		ChromeOptions options=new ChromeOptions();
		
		File file=new File("C:\\Users\\jyoti.soudi\\Automation\\uBlock-Origin-Chrome-Web-Store.crx");
		
		options.addExtensions(file);
		
		WebDriver driver=new ChromeDriver(options);
		
		driver.get("https://text-compare.com/");
	}

}
