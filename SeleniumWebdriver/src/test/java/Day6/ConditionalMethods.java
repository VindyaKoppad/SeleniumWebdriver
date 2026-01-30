package Day6;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ConditionalMethods {
	public static void main(String[] args) {
		//https://demo.nopcommerce.com/
		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.nopcommerce.com/");
		
		//isdisplayed()
		//WebElement logo=driver.findElement(By.xpath("//img[@alt=\"nopCommerce demo store\"]"));
		//System.out.println("Logo status="+logo.isDisplayed());
		
		//boolean logodisp=driver.findElement(By.xpath("//img[@alt=\"nopCommerce demo store\"]")).isDisplayed();
		//System.out.println(logodisp);
		
		//isEnabled()
		//boolean enablestatus=driver.findElement(By.xpath("//input[@name=\"q\"]")).isEnabled();
		//System.out.println("enables status="+enablestatus);
		
		//isSelected()
		WebElement excellent=driver.findElement(By.xpath("//input[@id=\"pollanswers-1\"]"));
		WebElement Good=driver.findElement(By.xpath("//input[@id=\"pollanswers-2\"]"));
		
		System.out.println("Before selection status");
		System.out.println(excellent.isSelected());
		System.out.println(Good.isSelected());
		
		System.out.println("after selection status");
		excellent.click();
		System.out.println(excellent.isSelected());
		System.out.println(Good.isSelected());
		
		
	}

}
