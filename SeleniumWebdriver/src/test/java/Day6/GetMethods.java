package Day6;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetMethods {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		
		//https://www.orangehrm.com/
		
		//get(url)-->open the url in web browser
		driver.get("https://www.orangehrm.com/");
		driver.manage().window().maximize();
		
		//getTitle()--> returns the title of the page
		System.out.println(driver.getTitle());
		
		//getCurrentUrl()--> returns current url of the page
		System.out.println(driver.getCurrentUrl());
		
		//getWindowHandle()--> returns the ID of the single browser window
		String windowid=driver.getWindowHandle();
		System.out.println(windowid);
		
		//getWindowHandles()---> returns the ID of the multiple browser window
		
		Set<String> windowids=driver.getWindowHandles();
		System.out.println(windowids);
		
		//getPageSource()---> returns the source of the page 
		//System.out.println(driver.getPageSource());

		
	}
}
