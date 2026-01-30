package Day7;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWaitDemo {
	public static void main(String[] args) {
		//explicit wait
		//Step1: Declaration Step2: use 
		
		WebDriver driver=new ChromeDriver();
		
		//Declaration
		WebDriverWait mywait=new WebDriverWait(driver,Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		//use
		WebElement name=mywait.until(ExpectedConditions.visibilityOfElementLocated(By.id("name")));
		name.sendKeys("test");
		
		//not using explicit wait
		driver.findElement(By.id("email")).sendKeys("test@gmail.com");
		
		//use
		//button[text()="Submit" and @class="submit-btn"]
		WebElement submitbtn=mywait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()=\"Submit\" and @class=\"submit-btn\"]")));
		submitbtn.click();
		
		//driver.close();
	}

}
