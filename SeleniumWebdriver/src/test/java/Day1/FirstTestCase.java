package Day1;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.WebDriver;
/*
 * 
 Test Case
 1. Launch Browser(chrome) 
 2. open URL https://www.opencart.com/ or https://demo.opencart.com/
 3. Validate title should be "Your Store"
 4. Close browser
  
  */
public class FirstTestCase {

	public static void main(String[] args) {
		//1. Launch Browser(Chrome) 
		
		//ChromeDriver driver=new ChromeDriver();
		WebDriver driver=new ChromeDriver();
		//WebDriver driver=new EdgeDriver();
		
		//2. open URL https://www.opencart.com/
		driver.get("https://www.opencart.com/");
		
		//3. Validate title should be "Your Store"
		String act_title=driver.getTitle();
		if(act_title.equals("OpenCart - Open Source Shopping Cart Solution")) {
			System.out.println("Test Passed");
		}
		else {
			System.out.println("Test Failed");
		}
		
		//4. Close browser
		driver.close();
		//driver.quit();

	}

}
