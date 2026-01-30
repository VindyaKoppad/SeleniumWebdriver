package Day27;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage2 {

	WebDriver driver;
	//constructor
	 LoginPage2(WebDriver driver){
		 this.driver=driver;
		 //initElements will initiate all the elements using driver, applicable to all the elements
		 PageFactory.initElements(driver, this);
	 }
	 
	 //Locators
	 @FindBy(xpath="//a[text()=\"Log in\"]") WebElement login_hlink;
	 @FindBy(id="loginusername") WebElement username;
	 @FindBy(id="loginpassword") WebElement password;
	 @FindBy(xpath="//button[text()=\"Log in\"]") WebElement login_btn;
	 
	 @FindBy(tagName="a") List<WebElement> links;
	 
	 
	 //Action methods
	 public void loginhlink() {
			login_hlink.click();
		}
		public void setUsername(String user) {
			username.sendKeys(user);
		}
		public void setPassword(String pwd) {
			password.sendKeys(pwd);
		}
		public void clickLogin() {
			login_btn.click();
		}
	 
	
}
