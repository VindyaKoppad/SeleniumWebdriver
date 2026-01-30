package Day10;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleFrames {
public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	
	driver.get("https://ui.vision/demo/webtest/frames/");
	driver.manage().window().maximize();
	
	//Frame 1
	WebElement frame1=driver.findElement(By.xpath("//frame[@src=\"frame_1.html\"]"));
	driver.switchTo().frame(frame1); //Passing frame as WebElement
	driver.findElement(By.xpath("//input[@name=\"mytext1\"]")).sendKeys("TestFrame1");
	
	driver.switchTo().defaultContent(); //Go back to main page
	
	//Frame 2
	WebElement frame2=driver.findElement(By.xpath("//frame[@src=\"frame_2.html\"]"));
	driver.switchTo().frame(frame2);
	driver.findElement(By.xpath("//input[@name=\"mytext2\"]")).sendKeys("TestFrame2");
	driver.switchTo().defaultContent();
	
	// Frame 3 and inner iframe part of frame3
	//frame 3
	WebElement frame3=driver.findElement(By.xpath("//frame[@src=\"frame_3.html\"]"));
	driver.switchTo().frame(frame3);
	driver.findElement(By.xpath("//input[@name=\"mytext3\"]")).sendKeys("TestFrame3");
	
	//inner iframe -part of frame3
	//switching to frame as index- recommended only when single frame is present
	driver.switchTo().frame(0);
	driver.findElement(By.xpath("//div[@id=\"i9\"]//div[@class=\"AB7Lab Id5V1\"]")).click();
	driver.switchTo().defaultContent();
	
	//Interacting with webElement using javascript executor
	
	//WebElement rdbutton=driver.findElement(By.xpath("//div[@id=\"i9\"]//div[@class=\"AB7Lab Id5V1\"]"));
	//JavascriptExecutor js=(JavascriptExecutor)driver;
	//js.executeScript("arguments[0].click();", rdbutton);
	
	
}
}
