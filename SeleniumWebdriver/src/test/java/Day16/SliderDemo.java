package Day16;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SliderDemo {
public static void main(String[] args) {
	
	WebDriver driver=new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://www.jqueryscript.net/demo/Price-Range-Slider-jQuery-UI/");
	driver.manage().window().maximize();
	
	//Min Slider
	WebElement min_slider=driver.findElement(By.xpath("//span[@class=\"ui-slider-handle ui-corner-all ui-state-default\" and @style=\"left: 0%;\"]"));
	System.out.println("Default location of min slider "+min_slider.getLocation()); //(59,250)=(x,y)
	Actions action=new Actions(driver);
	action.dragAndDropBy(min_slider, 100, 250).perform(); //(x=50+100)(y=same position=250)
	System.out.println("Min slider location after slide "+min_slider.getLocation());// (159,251)
	
	//Maximum slider
	WebElement max_slider=driver.findElement(By.xpath("//span[@class=\"ui-slider-handle ui-corner-all ui-state-default\" and @style=\"left: 100%;\"]"));
	System.out.println("Default location of max slider "+max_slider.getLocation()); //(683,252)
	Actions action1=new Actions(driver);
	action1.dragAndDropBy(max_slider, -100, 250).perform(); 
	System.out.println("Max slider location after slide "+max_slider.getLocation()); //(583.252)
	
	
	
	
	
	
	
	
	
	
}
}
