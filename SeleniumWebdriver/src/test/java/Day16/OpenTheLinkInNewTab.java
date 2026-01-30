package Day16;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class OpenTheLinkInNewTab {
public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://testautomationpractice.blogspot.com/");
	driver.manage().window().maximize();
	
	WebElement course=driver.findElement(By.xpath("//a[contains(text(),\"Udemy Courses\")]"));
	Actions action=new Actions(driver);
	//cmd +course
	action.keyDown(Keys.COMMAND).click(course).keyUp(Keys.COMMAND).perform();
	
	//switching to course window
	List<String> id=new ArrayList(driver.getWindowHandles());
	driver.switchTo().window(id.get(1));
	//Performing action on child window
	Boolean status=driver.findElement(By.xpath("//u[contains(text(),\"UDEMY COURSES\")]")).isDisplayed();
	System.out.println(status);
	//Switching back to parent window
	driver.switchTo().window(id.get(0));
	
	
	
	
	
}
}
