package Day15;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDropAction {
public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://demo.automationtesting.in/Static.html");
	driver.manage().window().maximize();
	
	Actions action =new Actions(driver);
	
	WebElement logo=driver.findElement(By.id("angular"));
	WebElement area=driver.findElement(By.id("droparea"));
	action.dragAndDrop(logo, area).perform();
	
	
	
	
	
	
	
	
	
	
	
	
}
}
