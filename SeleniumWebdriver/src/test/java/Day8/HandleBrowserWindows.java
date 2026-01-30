package Day8;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleBrowserWindows {

	public static void main(String[] args) {
		
		//getWindowHandles()
		WebDriver driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.orangehrm.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//div[@class='mobile-trial-btn']//input[@id='Form_submitForm_action_request']")).sendKeys("test@gmail.com");
		
		Set<String> windowIDs=driver.getWindowHandles();
	/*	
		//Accessing the window IDs 
		//Approach1
		List<String> windowIDList=new ArrayList(windowIDs);
		String parentID=windowIDList.get(0);
		String childID=windowIDList.get(1);
		
		//Switching to child window
		driver.switchTo().window(childID);
		System.out.println(driver.getTitle());
		
		//switch to parent window
		driver.switchTo().window(parentID);
		System.out.println(driver.getTitle());
		*/
		
		//Approach2
		for(String winID:windowIDs) {
			String title=driver.switchTo().window(winID).getTitle();
			if(title.equals("OrangeHRM")) {
				System.out.println(driver.getCurrentUrl());
				//validation on the parent window
			}
		}
		
		
		
		
		
		
		
		
	}
}
