package Day15;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleclickAction {
public static void main(String[] args) {
	
	WebDriver driver=new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://testautomationpractice.blogspot.com/");
	driver.manage().window().maximize();
	
	WebElement box1=driver.findElement(By.id("field1"));
	WebElement box2=driver.findElement(By.id("field2"));
	WebElement button=driver.findElement(By.xpath("//button[@ondblclick=\"myFunction1()\"]"));
	
	box1.clear();
	box1.sendKeys("Hello");

	Actions action =new Actions(driver);
	action.doubleClick(button).perform();
	
	//Validation : box 2 should contain same text
	String text2=box2.getAttribute("value");
	System.out.println(text2);
	if(text2.equals("Hello")) {
		System.out.println("Text copied successfully");
	}
	else {
		System.out.println("Text not copied");
	}
	
	
	
}
}
