package Day14;

import java.time.Duration;
import java.time.Month;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DatePickerDemo2 {
	
/*	 //To convert Months from string to Month Object type
	static Month ConvertMonth(String month) {
		HashMap<String, Month> monthMap=new HashMap<String,Month>();
		
		monthMap.put("January", Month.JANUARY);
		monthMap.put("February", Month.FEBRUARY);
		monthMap.put("March", Month.MARCH);
		monthMap.put("April", Month.APRIL);
		monthMap.put("May", Month.MAY);
		monthMap.put("June", Month.JUNE);
		monthMap.put("July", Month.JULY);
		monthMap.put("August", Month.AUGUST);
		monthMap.put("September", Month.SEPTEMBER);
		monthMap.put("October", Month.OCTOBER);
		monthMap.put("November", Month.NOVEMBER);
		monthMap.put("December", Month.DECEMBER);
		
		Month vmonth=monthMap.get(month)
;
		if(vmonth==null) {
			System.out.println("Invalid Month");
		}
		return vmonth;
		
	}
	*/
	static void selectDate(WebDriver driver,String requiredyear,String requiredmonth,String requireddate) {
		//Select Year
		WebElement dropdown=driver.findElement(By.xpath("//select[@class=\"ui-datepicker-year\"]"));
		Select select=new Select(dropdown);
		select.selectByVisibleText(requiredyear);
		
		//Select Month
		/*
		//Type 1
		//If Month is Text then convert string to month object 
		//Select display month
		while(true) {
			String  displayeMonth=driver.findElement(By.xpath("//select[@class=\"ui-datepicker-month\"]"));
			//Converting month string to month objects
			Month expectedMonth=ConvertMonth(requiredmonth);
			Month currentMonth=ConvertMonth(displayeMonth);
			//compare
			int	result=expectedMonth.compareTo(currentMonth);
			
			//if result<0 months is past
			//if result>0 months is in future
			//if result=0 months are equal
			if(result<0) {
				driver.findElement(By.xpath("//span[@class=\"ui-icon ui-icon-circle-triangle-w\"]")).click();
			}
			else if(result>0) {
				driver.findElement(By.xpath("//span[@class=\"ui-icon ui-icon-circle-triangle-e\"]")).click();
			}
			else {
				break;
			}
		}
		*/
		//Type 2 if Month is in text format 
		WebElement displayedMonth=driver.findElement(By.xpath("//select[@class=\"ui-datepicker-month\"]"));
		Select month=new Select(displayedMonth);
		month.selectByVisibleText(requiredmonth);
		
		//Select Date
		List<WebElement> alldates=driver.findElements(By.xpath("//table[@class=\"ui-datepicker-calendar\"]//tbody//tr//td//a"));
		for(WebElement dd:alldates) {
			if(dd.getText().equals(requireddate)) {
				dd.click();
				break;
			}
		}
		
	}
	
public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://testautomationpractice.blogspot.com/");
	driver.manage().window().maximize();
	
	
	String requiredyear="2026";
	String requiredmonth="Dec";
	String requireddate="18";
	driver.findElement(By.xpath("//input[@id=\"txtDate\"]")).click();
	selectDate(driver,requiredyear,requiredmonth,requireddate);
	
}
}
