package Day19;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ShadowDOMElements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://books-pwakit.appspot.com/");
		driver.manage().window().maximize();
		
		//Handle shadow dom
		SearchContext shoadow1=driver.findElement(By.cssSelector("book-app[apptitle='BOOKS'")).getShadowRoot();
		shoadow1.findElement(By.cssSelector("#input")).sendKeys("Test");
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
