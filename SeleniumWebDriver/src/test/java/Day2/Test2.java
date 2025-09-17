package Day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test2 {

	public static void main(String[] args) {
		WebDriver driver =new ChromeDriver();
		//driver.get("https://demo.nopcommerce.com/");
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		//tag and id
		//driver.findElement(By.cssSelector("input#twotabsearchtextbox")).sendKeys("Pants");
		//driver.findElement(By.cssSelector("#twotabsearchtextbox")).sendKeys("Pants");
		
		//tag and class
		//driver.findElement(By.cssSelector("input.nav-input")).sendKeys("T-Shirt");
		//driver.findElement(By.cssSelector(".nav-input")).sendKeys("T-Shirt");
		
		//tag and attribute
		//driver.findElement(By.cssSelector("input[placeholder=\"Search Amazon.in\"]")).sendKeys("Laptop");
		//driver.findElement(By.cssSelector("input[placeholder='Search Amazon.in']")).sendKeys("laptpos");
		
		//driver.findElement(By.cssSelector("input.nav-input[placeholder='Search Amazon.in']")).sendKeys("Electical items");
		driver.findElement(By.cssSelector("input.nav-input[name='field-keywords']")).sendKeys("laptpos under 30,000");
	}

}
