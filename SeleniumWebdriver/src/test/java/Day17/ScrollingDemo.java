package Day17;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollingDemo {
public static void main(String[] args) {
	
	WebDriver driver=new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://www.countries-ofthe-world.com/flags-of-the-world.html");
	driver.manage().window().maximize();
	
	JavascriptExecutor js=(JavascriptExecutor)driver; //bottom up type casting 

	//1. scroll down page by pixel number
	//js.executeScript("window.scrollBy(0,1000)", "");
	//System.out.println(js.executeScript("return window.pageYOffset;"));
	
	//2. Scroll the page till element is visible
	//WebElement ele=driver.findElement(By.xpath("//div[text()=\"Read next\"]"));
	//js.executeScript("arguments[0].scrollIntoView();", ele);
	//System.out.println(js.executeScript("return window.pageYOffset;"));//9536
	
	//3. Scroll page till end of the page
	js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
	System.out.println(js.executeScript("return window.pageYOffset;"));
	
	//4. scrolling to initial position of the page
	js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");
	System.out.println(js.executeScript("return window.pageYOffset;"));
	
	
	
	
}
}
