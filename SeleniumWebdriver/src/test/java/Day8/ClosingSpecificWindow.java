package Day8;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClosingSpecificWindow {
public static void main(String[] args) {
	
	
	WebDriver driver=new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	
	driver.get("https://www.orangehrm.com/");
	driver.manage().window().maximize();
	
	driver.findElement(By.xpath("//div[@class='mobile-trial-btn']//input[@id='Form_submitForm_action_request']")).sendKeys("test@gmail.com");
	
	Set<String> windowIDs=driver.getWindowHandles();
	
	for(String winID:windowIDs) {
		String title=driver.switchTo().window(winID).getTitle();
		if(title.equals("OrangeHRM")|| title.equals("some other title"))
		{
			driver.close();
		}
	}
	
	
	
}
}
