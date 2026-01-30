package Day2;

import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class locatorsTask {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.demoblaze.com/");
		driver.manage().window().maximize();
		
		//find total number of links
		//List<WebElement> totallinks=driver.findElements(By.className("navbar-nav ml-auto"));
		//System.out.println("total links"+totallinks.size());
		
		List<WebElement> totallinks=driver.findElements(By.tagName("a"));
		System.out.println("total links="+totallinks.size());
		
		//find total number of images
		List<WebElement> totalimages=driver.findElements(By.tagName("img"));
		System.out.println("total images="+totalimages.size());
		
		//linktext 
		//driver.findElement(By.linkText("About us")).click();

		//partiallinkText
		driver.findElement(By.partialLinkText("About")).click();
		
		
		
		
	}
}
