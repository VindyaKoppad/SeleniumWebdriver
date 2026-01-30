package Day9;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleAlerts {
public static void main(String[] args) {
	
	//https://the-internet.herokuapp.com/javascript_alertss
	WebDriver driver=new ChromeDriver();
	driver.get("https://the-internet.herokuapp.com/javascript_alerts");
	driver.manage().window().maximize();
	
	//1.Simple Alert
	driver.findElement(By.xpath("//button[text()=\"Click for JS Alert\"]")).click();
	//driver.switchTo().alert().accept(); --simple 
	Alert myalert=driver.switchTo().alert();//if we want to perform any action
	System.out.println(myalert.getText());
	myalert.accept();
	
	//2.Confirmation alert
	driver.findElement(By.xpath("//button[text()=\"Click for JS Confirm\"]")).click();
	//driver.switchTo().alert().accept();
	driver.switchTo().alert().dismiss();
	
	//3. Prompt alert
	driver.findElement(By.xpath("//button[text()=\"Click for JS Prompt\"]")).click();
	Alert mypromptalert=driver.switchTo().alert();
	mypromptalert.sendKeys("Welcome");
	mypromptalert.accept();
	
	
	
	
	
	
	
	
}
	
}
