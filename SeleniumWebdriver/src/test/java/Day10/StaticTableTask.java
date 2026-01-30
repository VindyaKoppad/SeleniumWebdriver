package Day10;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class StaticTableTask {
public static void main(String[] args) {
	// https://blazedemo.com/
	/*
	 * Choose departure and destination click on flight
	 * Find the lowest price flight
	 * Logic--Store in Array->Sort->first value will be minimum price
	 * click on choose this flight
	 * fill all details - check box- purchase flight
	 * Verify the Thank you message 
	 */
	
	WebDriver driver=new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://blazedemo.com/");
	driver.manage().window().maximize();
	
	WebElement departure=driver.findElement(By.name("fromPort"));
	Select depa=new Select(departure);
	depa.selectByVisibleText("Mexico City");
	WebElement destination=driver.findElement(By.name("toPort"));
	Select dest=new Select(destination);
	dest.selectByVisibleText("New York");
	driver.findElement(By.xpath("//input[@type=\"submit\"]")).click();
	
	int row=driver.findElements(By.xpath("//table[@class='table']//tr")).size();
	System.out.println(row);
	int col=driver.findElements(By.xpath("//table[@class='table']//th")).size();
	System.out.println(col);
	/*
	for(int r=0;r<=row;r++) {
		List<WebElement> prices=driver.findElements(By.xpath("//table[@class=\"table\"]//tr["+r+"]//td[6]"));
	
	
	}*/
	//select United Airlines flights
	
	for(int r=1;r<=row;r++) {
		String airline=driver.findElement(By.xpath("//table[@class=\"table\"]//tr["+r+"]//td[3]")).getText();
		if(airline.equals("United Airlines")) {
			driver.findElement(By.xpath("//table[@class=\"table\"]//tr["+r+"]//td[1]//input[@type=\"submit\"]")).click();
		}
	//System.out.println(airline);
	}
	
	WebElement frame=driver.findElement(By.xpath("//form[@action=\"https://blazedemo.com/confirmation.php\"]"));
	driver.switchTo().frame(frame);
	//driver.findElement(By.name("inputName")).sendKeys("Test");
	driver.findElement(By.xpath("//input[@name=\"inputName\"]")).sendKeys("Test");
	driver.findElement(By.id("address")).sendKeys("India");
	driver.findElement(By.id("city")).sendKeys("Bangalore");
	driver.findElement(By.id("state")).sendKeys("KA");
	driver.findElement(By.id("zipCode")).sendKeys("123");
	
	WebElement cardtype=driver.findElement(By.name("cardType"));
	Select card=new Select(cardtype);
	card.selectByVisibleText("Visa");
	
	driver.findElement(By.id("creditCardMonth")).sendKeys("5");
	driver.findElement(By.id("creditCardYear")).sendKeys("2020");
	driver.findElement(By.id("nameOnCard")).sendKeys("Test");
	driver.findElement(By.name("rememberMe")).click();
	driver.findElement(By.xpath("//input[@value=\"Purchase Flight\"]")).click();
	
	
	
	
	
}
}
