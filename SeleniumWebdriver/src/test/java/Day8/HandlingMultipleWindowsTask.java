package Day8;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingMultipleWindowsTask {
public static void main(String[] args) {
	
	// https://testautomationpractice.blogspot.com/
	/* 
	 * 1. Provide string and search for it
	 * 2.Count number of links
	 * 3.Click on each link using for loop
	 * 4.get window IDs for every browser windows
	 * 5.close specific browser window
	 *
	 */
	
	WebDriver driver=new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://testautomationpractice.blogspot.com/");
	driver.manage().window().maximize();
	
	driver.findElement(By.className("wikipedia-search-input")).sendKeys("Selenium");
	driver.findElement(By.xpath("//input[@type='submit']")).click();
	
	List<WebElement> linkcount=driver.findElements(By.xpath("//a[contains(text(),'Selenium')]"));
	System.out.println("Total number of links = "+linkcount.size());
	
	for (int i=0;i<linkcount.size();i++) {
	WebElement linktoclick=linkcount.get(i);
	
	if(linktoclick.isDisplayed() && linktoclick.isEnabled()) {
		linktoclick.click();
	}
	}
	String parentWindowID=driver.getWindowHandle();
	Set<String> allwindowIDs=driver.getWindowHandles();
	for(String windowID:allwindowIDs) {
		if(!windowID.equals(parentWindowID)) {
			String title=driver.switchTo().window(windowID).getTitle();
			System.out.println(title);
			/*
			 	if(title.equals("Selenium")) {
				// skin-client-pref-vector-feature-custom-font-size-value-0
				boolean smallselected=driver.findElement(By.id("skin-client-pref-vector-feature-custom-font-size-value-0")).isSelected();
				System.out.println("Radio button selected status "+smallselected);
			}
			*/
			
			driver.close();
		}
	}
	driver.quit();
}

}
