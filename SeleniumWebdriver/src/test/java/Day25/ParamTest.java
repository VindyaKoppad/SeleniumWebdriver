package Day25;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.AssertJUnit;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParamTest {

	WebDriver driver;
	
	@BeforeClass
	@Parameters({"browser"})
	void setup(String br) {
		switch(br) {
		case "chrome": driver=new ChromeDriver(); break;
		case "safari":driver=new SafariDriver(); break;
		case "firefox": driver=new FirefoxDriver(); break;
		default: System.out.println("Invalid browser"); return;
		}
		
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.demoblaze.com/index.html");
	}
	@Test(priority=1)
	void testLogo() {
		boolean status=driver.findElement(By.xpath("//a[@class=\"navbar-brand\"]//img")).isDisplayed();
		AssertJUnit.assertEquals(status, true);
	}
	@Test(priority=2)
	void testTitle() {
		AssertJUnit.assertEquals(driver.getTitle(), "STORE");
	}
	@Test(priority=3)
	void testURL() {
		AssertJUnit.assertEquals(driver.getCurrentUrl(), "https://www.demoblaze.com/index.html");
	}
	
	@AfterClass
	void tearDown() {
		driver.close();
	}
	
	
	
	
	
}
