package Day8;

import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigationalCommands {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		//navigate().to()
		//driver.get("https://demo.nopcommerce.com/"); //accepts only String
		
		//URL myurl=new URL("https://demo.nopcommerce.com/");//creating URL object 
		//driver.navigate().to(myurl); //accepts URL Object 
		
		driver.navigate().to("https://demo.nopcommerce.com/"); //accepts String 
		//driver.manage().window().maximize();
		
		driver.navigate().to("https://testautomationpractice.blogspot.com/");
		
		driver.navigate().back();
		System.out.println(driver.getCurrentUrl());//https://demo.nopcommerce.com/
		
		driver.navigate().forward();
		System.out.println(driver.getCurrentUrl());//https://testautomationpractice.blogspot.com/
		
		driver.navigate().refresh();
		
	}
}
