package Day13;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DynamicTableWithPagination {
public static void main(String[] args) {
	
	WebDriver driver=new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://practice.expandtesting.com/dynamic-pagination-table");
	driver.manage().window().maximize();
	//get total number of pages
	String text=driver.findElement(By.xpath("//div[contains(text(),'entries')]")).getText();
	int total_entries=Integer.parseInt(text.substring(text.indexOf("of")+2, text.indexOf("entries")-1));
	System.out.println(total_entries);
	
	
	
	
	
	
	
	
	
}
}
