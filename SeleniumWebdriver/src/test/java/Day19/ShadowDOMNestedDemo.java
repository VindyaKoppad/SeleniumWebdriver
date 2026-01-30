package Day19;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ShadowDOMNestedDemo {
public static void main(String[] args) {
	
	WebDriver driver=new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://dev.automationtesting.in/shadow-dom");
	driver.manage().window().maximize();
	
	SearchContext shoadow1=driver.findElement(By.cssSelector("#shadow-root")).getShadowRoot();
	String text=shoadow1.findElement(By.cssSelector("#Shadow Element")).getText();
	System.out.println(text);
	//driver.close();
	
	
	
	
}
}
