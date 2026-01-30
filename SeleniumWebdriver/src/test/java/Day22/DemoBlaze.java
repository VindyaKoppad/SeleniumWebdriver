package Day22;

import org.testng.annotations.Test;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class DemoBlaze {
	
	WebDriver driver;
	
	@Test(priority=1)
	void openapp() {
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.demoblaze.com/index.html");
		driver.manage().window().maximize();
	}
	@Test(priority=2)
	void logo() {
		
		boolean logo=driver.findElement(By.xpath("//a[@class=\"navbar-brand\"]/img")).isDisplayed();
		System.out.println("logo displayed is "+logo);
		
	}
	@Test(priority=3)
	void login() {
		driver.findElement(By.xpath("//a[@id=\"login2\"]")).click();
		driver.findElement(By.id("loginusername")).sendKeys("Vindya");
		driver.findElement(By.id("loginpassword")).sendKeys("Test12345");
		driver.findElement(By.xpath("//button[text()=\"Log in\"]")).click();
		
	}
	@Test(priority=4)
	void logout() {
		
		
		
	}
	
	
}
