package Day14;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DatePickerDemo {
	//Selecting future date
	static void SelectFutureDate(WebDriver driver,String year,String month,String date) {
		//Select month and year 
		while(true) {
			String currentMonth=driver.findElement(By.xpath("//span[@class=\"ui-datepicker-month\"]")).getText();//Current month
			String currentYear=driver.findElement(By.xpath("//span[@class=\"ui-datepicker-year\"]")).getText();
			 if(currentMonth.equals(month) && currentYear.equals(year)) {
				 break;
			 }
			driver.findElement(By.xpath("//span[@class=\"ui-icon ui-icon-circle-triangle-e\"]")).click(); //Next 
			//driver.findElement(By.xpath("//span[2class='ui-icon ui-icon-circle-triangle-w']")).click(); //Previous
		}
		
		//select the date 
		List<WebElement> alldates=driver.findElements(By.xpath("//table[@class=\"ui-datepicker-calendar\"]//tbody//tr//td//a"));
		for(WebElement dd:alldates) {
			if(dd.getText().equals(date)) {
				dd.click();
				break;
			}
		}
	}
	//Selecting Past date
	static void SelectPastDate(WebDriver driver,String year,String month,String date) {
		//Select month and year 
		while(true) {
			String currentMonth=driver.findElement(By.xpath("//span[@class=\"ui-datepicker-month\"]")).getText();//Current month
			String currentYear=driver.findElement(By.xpath("//span[@class=\"ui-datepicker-year\"]")).getText();
			 if(currentMonth.equals(month) && currentYear.equals(year)) {
				 break;
			 }
				
			driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-w']")).click(); //Previous
		}
			
		//select the date 
		List<WebElement> alldates=driver.findElements(By.xpath("//table[@class=\"ui-datepicker-calendar\"]//tbody//tr//td//a"));
		for(WebElement dd:alldates) {
			if(dd.getText().equals(date)) {
				dd.click();
				break;
			}
		}
	}
	
public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://jqueryui.com/datepicker/");
	driver.manage().window().maximize();
	//Switch to frame - using index
	driver.switchTo().frame(0);
	//Method 1 Using sendKeys() method
	//driver.findElement(By.xpath("//input[@id=\"datepicker\"]")).sendKeys("05/22/2026");//mm/dd/yyyy
	
	//Method 2 using date picker
	//expected data 
	String year="2020";
	String month="March";
	String date="20";
	
	driver.findElement(By.xpath("//input[@id=\"datepicker\"]")).click();//opens date picker
	
	//SelectFutureDate(driver,year,month,date);
	SelectPastDate(driver,year,month,date);
	
	
	
	
	
}
}
