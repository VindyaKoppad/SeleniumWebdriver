package Day27;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

	WebDriver driver;
	//Constructor
	LoginPage(WebDriver driver){
		this.driver=driver;
	}
	//Locators
	By login_hlink=By.xpath("//a[text()=\"Log in\"]");
	By username=By.id("loginusername");
	By password=By.id("loginpassword");
	By login_btn=By.xpath("//button[text()=\"Log in\"]");
	
	//Action methods
	public void loginhlink() {
		driver.findElement(login_hlink).click();
	}
	public void setUsername(String user) {
		driver.findElement(username).sendKeys(user);
	}
	public void setPassword(String pwd) {
		driver.findElement(password).sendKeys(pwd);
	}
	public void clickLogin() {
		driver.findElement(login_btn).click();
	}
	
}
