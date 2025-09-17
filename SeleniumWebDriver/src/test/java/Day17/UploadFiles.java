package Day17;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UploadFiles {

	public static void main(String[] args) {
		 WebDriver Driver=new ChromeDriver();
	     
	     Driver.get("https://davidwalsh.name/demo/multiple-file-upload.php");
	     Driver.manage().window().maximize();
	     
	     Driver.findElement(By.xpath("//input[@id='filesToUpload']")).sendKeys("C:\\Users\\jyoti.soudi\\Automation\\selenium-java-4.32.0\\LICENSE");
	     Driver.findElement(By.xpath("))
	}

}
