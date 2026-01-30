package Day15;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHover {
public static void main(String[] args) {
	
	WebDriver driver=new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://www.orangehrm.com/en/orangehrm-starter-open-source-software");
	driver.manage().window().maximize();
	
	WebElement solutions=driver.findElement(By.xpath("//a[@class=\"nav-link\")]"));
	WebElement connectors=driver.findElement(By.xpath("//div[@class=\"left-sub-menu\"]//a[contains(text(),\"Connectors\")]"));
	
	Actions action=new Actions(driver);
	action.moveToElement(solutions).moveToElement(connectors).click().build().perform();
	
	
	
	
	
	
	
}
}
