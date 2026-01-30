package Day11;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BootstrapDropDown {
public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	
	driver.get("https://www.jquery-az.com/10-demos-of-bootstrap-multiselect-dropdown-by-using-jquery/");
	driver.manage().window().maximize();
	
	driver.findElement(By.xpath("//button[contains(@class,'multiset')]")).click(); //opens dropdown options
	
	//1. Select single option
	driver.findElement(By.xpath("//input[@value='java']")).click();
	
	//2. Capture all the options and find out size
	List<WebElement> options=driver.findElements(By.xpath("//ul[contains(@class,'myltiset')]//label"));
	System.out.println("Number of options "+options.size()); //14
	
	//3. printing the options from dropdown
	/*for(WebElement op:options) {
		System.out.println(op.getText());
	}*/
	
	//4. Select multiple options
	for(WebElement op:options) {
		String option=op.getText();
		if(option.equals("java") || option.equals("Python") || option.equals("MySQL")) {
			op.click();
		}
		
	}
	
	
	
	
	
	
	
	
}
}
