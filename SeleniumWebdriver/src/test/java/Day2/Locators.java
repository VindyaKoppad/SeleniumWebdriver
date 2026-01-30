package Day2;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;


public class Locators {
	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.opencart.com/");
		driver.manage().window().maximize();
		
		//Name 
		//driver.findElement(By.name("newsletter")).sendKeys("test@gmail.com");
		
		//Id 
		//boolean disp=driver.findElement(By.id("navbar-collapse-header")).isDisplayed();
		//System.out.println(disp);
		
		//linkText and partiallinkText
		//driver.findElement(By.linkText("Features")).click();
		//driver.findElement(By.partialLinkText("Feature")).click();
		
		//Classname- ui class name if common in all li 
		//List<WebElement> tags=driver.findElements(By.className("a"));
		//System.out.println("total number of links="+tags.size());
		
		//Tagname
		List<WebElement> tags=driver.findElements(By.tagName("a"));
		System.out.println("total number of links="+tags.size());
		
		List<WebElement> imgages=driver.findElements(By.tagName("img"));
		System.out.println("total number of links="+imgages.size());
		
		
		
	}

}
