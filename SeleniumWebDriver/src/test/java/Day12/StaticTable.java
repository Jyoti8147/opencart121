package Day12;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticTable {

	public static void main(String[] args) {
		WebDriver Driver=new ChromeDriver();
		Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 
		Driver.get("https://testautomationpractice.blogspot.com/");
	   int rows= Driver.findElements(By.xpath("//table[@name='BookTable']//tr")).size();
		//int rows=Driver.findElements(By.tagName("tr")).size();
		System.out.println("Number of Rows :"+ rows);
		
		int colum=Driver.findElements(By.xpath("//table[@name='BookTable']//th")).size();
		//int colum=Driver.findElements(By.tagName("th")).size();
		System.out.println("Number of Columns :"+ colum);
		
		String BookName= Driver.findElement(By.xpath("//table[@name='BookTable']//tr[5]//td[1]")).getText();
		System.out.println(BookName);
		
		System.out.println("BookName"+"\t"+"Author"+"\t"+"Subject"+"\t"+"Price");
		for(int r=2;r<=rows;r++) {
			for(int c=1;c<=colum;c++) {
				String Values= Driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td["+c+"]")).getText();
				System.out.print(Values+"\t");
			}
			System.out.println();
		}

	}

}
