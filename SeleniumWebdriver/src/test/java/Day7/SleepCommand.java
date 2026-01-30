package Day7;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SleepCommand {
public static void main(String[] args) {
	
	WebDriver driver=new ChromeDriver();
	driver.get("https://demo.nopcommerce.com/");
	
	try {
		Thread.sleep(3000);
	} catch (InterruptedException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	driver.findElement(By.name("q")).sendKeys("t-shirt");
	
}
	
	
}
