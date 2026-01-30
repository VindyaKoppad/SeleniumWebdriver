package Day18;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScreenshotDemo {
public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://testautomationpractice.blogspot.com/");
	driver.manage().window().maximize();
	
	//1. Full screenshot
	/*TakesScreenshot ts=(TakesScreenshot)driver;
	File sourcefile=ts.getScreenshotAs(OutputType.FILE);
	File targetFile=new File(System.getProperty("user.dir")+"\\screenshots\\fullpage.png");
	sourcefile.renameTo(targetFile);
	
	//2. capture the screenshot of specific section
	WebElement table=driver.findElement(By.xpath("//div[@id=\"HTML1\"]"));
	File sourcefile=table.getScreenshotAs(OutputType.FILE);
	File targetFile=new File(System.getProperty("user.dir")+"\\screenshots\\table.png");
	sourcefile.renameTo(targetFile);
	*/
	
	//3. Capture the screenshot of WebElement 
	WebElement logo=driver.findElement(By.xpath("//a[text()=\"Udemy Courses\"]"));
	File sourcefile=logo.getScreenshotAs(OutputType.FILE);
	File targetFile=new File("/Users/shash/eclipse-workspace/SeleniumWebdriver/screenshots/logo.png");
	sourcefile.renameTo(targetFile);
	
	
	
}

}
