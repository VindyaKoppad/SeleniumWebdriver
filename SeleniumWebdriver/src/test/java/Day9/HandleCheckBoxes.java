package Day9;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleCheckBoxes {
public static void main(String[] args) {
	
	//CheckBoxes
	WebDriver driver=new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://testautomationpractice.blogspot.com/");
	driver.manage().window().maximize();
	
	//1. Select specific checkbox
	//driver.findElement(By.id("sunday")).click();
	
	//2. Select Multiple checkboxex
	List<WebElement> checkboxes=driver.findElements(By.xpath("//input[@class=\"form-check-input\" and @type=\"checkbox\"]"));
	/*for (int i=0;i<checkboxes.size();i++) {
		checkboxes.get(i).click();
	}
	*/
	
	/*//Using Enhanced for loop
	for(WebElement checkbox:checkboxes) {
		checkbox.click();
	}
	*/
	
	//3. Select last 3 checkboxes
	//Total numbe rof checkboxes-how many checkboxes to select=starting index
	//7-3=4(Starting index)
	/*for (int i=4;i<=checkboxes.size();i++) {
		checkboxes.get(i).click();
	}*/
	
	//4. Select first 3 checkboxes
	/*for (int i=0;i<3;i++) {
		checkboxes.get(i).click();
	}*/
	
	//5.Unselect selected checkboxes
	for (int i=0;i<3;i++) {
		checkboxes.get(i).click();
	}
	
	try {
		Thread.sleep(5000);
	} catch (InterruptedException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
//	 //method 1
//	for (int i=0;i<3;i++) {
//		checkboxes.get(i).click();
//	}
	
	  for(int i=0;i<checkboxes.size();i++) {
		  if(checkboxes.get(i).isSelected()) {
			  checkboxes.get(i).click(); 
		  }
	  }
	 
	
	
	
	
	
	
	
	
	
	
}
}
