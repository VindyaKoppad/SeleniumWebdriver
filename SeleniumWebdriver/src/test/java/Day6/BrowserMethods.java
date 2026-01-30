package Day6;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserMethods {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		
		//https://www.orangehrm.com/
		//browser methods
		driver.get("https://www.orangehrm.com/");
		driver.manage().window().maximize();
		
		
		driver.close();//closes single browser 
		
		driver.quit();//closes all browser windows
	}

}
