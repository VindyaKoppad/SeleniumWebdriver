package Day10;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task {
public static void main(String[] args) {
	
	
	//https://ui.vision/demo/webtest/frames/
	/*
	 * 1. Switch to frame 5
	 * 2. click on link
	 * 3. switch to inner frame
	 * 4. check logo displayed or not
	 */
	
	WebDriver driver=new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	
	driver.get("https://ui.vision/demo/webtest/frames/");
	driver.manage().window().maximize();
	
	WebElement frame5=driver.findElement(By.xpath("//frame[@src=\"frame_5.html\"]"));
	driver.switchTo().frame(frame5);
	driver.findElement(By.linkText("https://a9t9.com")).click();
	boolean logoStatus=driver.findElement(By.xpath("//img[@src=\"/Content/Images/ui.vision.logo2.webp\"]")).isDisplayed();
	System.out.println("Frame 5 logo status "+logoStatus);
	driver.switchTo().defaultContent();
	driver.quit();
}
}
