package Day25;

import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.AssertJUnit;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderDemo {
	
	WebDriver driver;
	
	@BeforeClass
	void setup() {
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	@Test(dataProvider="dp")
	void testlogin(String username,String password) throws InterruptedException {
		driver.get("https://www.demoblaze.com/index.html");
		//driver.manage().window().maximize();
		driver.findElement(By.id("login2")).click();
		driver.findElement(By.id("loginusername")).sendKeys(username);
		driver.findElement(By.id("loginpassword")).sendKeys(password);
		driver.findElement(By.xpath("//button[text()=\"Log in\"]")).click();
		Thread.sleep(2000);
		boolean status=driver.findElement(By.id("nameofuser")).isDisplayed();
		
		if(status==true) {
			driver.findElement(By.xpath("//a[text()=\"Log out\"]")).click();
			AssertJUnit.assertTrue(true);
		}
		else {
			AssertJUnit.fail();
		}
	}
	@AfterClass
	void teardown() {
		driver.close();
	}
	
	@DataProvider(name="dp",indices= {0,2,3})
	Object[][] logindata(){
		
		Object data[][]= {
				{"Vindya","Test12345"},
				{"test1","test1234"},
				{"test2","test1235"},
				{"test3","test1236"},
		};
		return data;
	}
	
	
	
}
