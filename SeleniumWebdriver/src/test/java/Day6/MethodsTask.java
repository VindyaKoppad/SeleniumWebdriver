package Day6;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MethodsTask {
	public static void main(String[] args) {
		//get methods
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		System.out.println(driver.getTitle());
		
		System.out.println(driver.getCurrentUrl());
		
		//System.out.println(driver.getPageSource());
		
		System.out.println(driver.getWindowHandle());
		
		System.out.println(driver.getWindowHandles());
		
		//conditional methods
		boolean enabled=driver.findElement(By.xpath("//input[@id=\"name\"]")).isEnabled();
		System.out.println(enabled);
		
		System.out.println(driver.findElement(By.xpath("//input[@class=\"form-control\" and @id=\"name\"]")).isDisplayed());
		
		//driver.findElement(By.xpath("//input[@id=\"monday\"]")).click();
		//System.out.println(driver.findElement(By.xpath("//input[@class=\"form-check-input\" and @value=\"monday\"]")).isSelected());
		
		driver.findElement(By.xpath("//input[@id=\"sunday\"]//following::input[1]")).click();
		
		//driver.close();
		//driver.quit();
	}

}
