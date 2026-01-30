package Day26;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.AssertJUnit;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Demo {
	
	WebDriver driver;
	
	@BeforeClass
	void setup() {
		
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.demoblaze.com/index.html");
	}
	@Test(priority=1)
	void testLogo() {
		boolean status=driver.findElement(By.xpath("//a[@class=\"navbar-brand\"]//img")).isDisplayed();
		AssertJUnit.assertEquals(status, true);
	}
	@Test(priority=2)
	void testURL() {
		AssertJUnit.assertEquals(driver.getCurrentUrl(), "https://www.demoblaze.com/i.html");
	}
	
	@Test(priority=3,dependsOnMethods= {"testURL"})
	void testTitle() {
		AssertJUnit.assertEquals(driver.getTitle(), "STORE");
	}
	
	
	@AfterClass
	void tearDown() {
		driver.close();
	}
	
}
