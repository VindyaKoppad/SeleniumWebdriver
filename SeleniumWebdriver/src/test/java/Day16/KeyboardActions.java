package Day16;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyboardActions {
public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://text-compare.com/");
	driver.manage().window().maximize();
	
	//send the text
	driver.findElement(By.name("text1")).sendKeys("Hello");
	Actions action=new Actions(driver);
	//cmd + A - select the text
	action.keyDown(Keys.COMMAND).sendKeys("A").keyUp(Keys.COMMAND).perform();
	//cmd + C - copy the text
	action.keyDown(Keys.COMMAND).sendKeys("C").keyUp(Keys.COMMAND).perform();
	//cmd + TAB -shift to box 2
	action.keyDown(Keys.TAB).keyUp(Keys.TAB).perform();
	//cmd + V - paste the text
	action.keyDown(Keys.COMMAND).sendKeys("V").keyUp(Keys.COMMAND).perform();
	
	
	
	
	
	
	
	
	
}
}
