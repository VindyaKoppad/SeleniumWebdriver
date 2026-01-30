package Day11;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropdownTask {
public static void main(String[] args) {
	
	//Select Dropdown - Select class
	/* https://phppot.com/demo/jquery-dependent-dropdown-list-countries-and-states/
	* 1. count total number of options
	* 2. Print all the options
	* 3. Select one option
	*/
	
    WebDriver driver=new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
/*	driver.get("https://phppot.com/demo/jquery-dependent-dropdown-list-countries-and-states/");
	driver.manage().window().maximize();
	
	WebElement dropdown=driver.findElement(By.name("country"));
	Select select=new Select(dropdown);
	List<WebElement> options=select.getOptions();
	System.out.println("Total number of options "+options.size());
	for(WebElement option:options) {
		System.out.println(option.getText());
	}
	select.selectByVisibleText("India");
/*
	// 2. Multi select dropdown - Using xpath
		/* https://testautomationpractice.blogspot.com/
		 * Colors multi select box
		 */
	
	driver.get("https://testautomationpractice.blogspot.com/");
	driver.manage().window().maximize();
	
	driver.findElement(By.xpath(null));
	
	
	
	
	
	
	
	
	
	
}
}
