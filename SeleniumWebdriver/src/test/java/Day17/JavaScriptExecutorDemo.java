package Day17;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptExecutorDemo {
public static void main(String[] args) {
	
	WebDriver driver=new ChromeDriver();
	//ChromeDriver driver=new ChromeDriver();s
	
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://testautomationpractice.blogspot.com/");
	driver.manage().window().maximize();
	
	JavascriptExecutor js=(JavascriptExecutor)driver; //bottom up type casting 
//	JavascriptExecutor js=driver; 

	WebElement name=driver.findElement(By.id("name"));
	//Passing the text into input field - alternate of sendKeys() method
	js.executeScript("arguments[0].setAttribute('value','Test')", name);
	
	//Clicking on radio button
	WebElement rdbutton=driver.findElement(By.id("male"));
	js.executeScript("arguments[0].click()", rdbutton);
	
	
}
}
