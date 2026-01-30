package Day27;

import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.AssertJUnit;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class LoginTest {

	WebDriver driver;
	@BeforeClass
	void setup() {
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.demoblaze.com/index.html");
		driver.manage().window().maximize();
		
	}
	@Test
	void testLogin() {
		LoginPage2 lp=new LoginPage2(driver);
		lp.loginhlink();
		lp.setUsername("vindya");
		lp.setPassword("Test12345");
		lp.clickLogin();
		
		AssertJUnit.assertEquals(driver.getTitle(), "STORE");
	}
	@AfterClass
	void teardown() {
		driver.quit();
	}
	
}
