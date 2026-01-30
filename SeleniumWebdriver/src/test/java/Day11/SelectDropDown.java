package Day11;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropDown {
	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		//Locate dropdown element
		WebElement dropdownElement=driver.findElement(By.id("country"));
		//Create instance of select class
		Select dropdownCountry=new Select(dropdownElement);
		
		//Select option from the dropdown using select class methods
		//dropdownCountry.selectByVisibleText("France");
		//dropdownCountry.selectByValue("germany");
		dropdownCountry.selectByIndex(5);
		
		//Capturing all the options from the dropdown and printing it
		List<WebElement> options=dropdownCountry.getOptions();
		System.out.println("Total number of options in the dropdown are "+options.size());
		
		//Normal for loop
		/*for(int i=0;i<options.size();i++) {
			System.out.println(options.get(i).getText());
		}*/
		
		//Enhanced for loop
		for(WebElement op:options) {
			System.out.println(op.getText());
		}
		
	}

}
