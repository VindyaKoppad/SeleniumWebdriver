package Day4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathLocator {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		//driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		
		//absolute xpath
		
		//xpath using single attribute
		//driver.findElement(By.xpath("//input[@name='q']")).sendKeys("T-shirt");
		
		//xpath using multiple attributes
		//driver.findElement(By.xpath("//input[@name='q'][@id='small-searchterms']")).sendKeys("T-shirt");
		
		//xpath using and / or operator
		//driver.findElement(By.xpath("//input[@name='q' and @id='small-searchterms']")).sendKeys("T-shirt");
		//driver.findElement(By.xpath("//input[@name='q' or @id='small-searchterms']")).sendKeys("T-shirt");
	
		//failed cases
		//driver.findElement(By.xpath("//input[@name='q' and @id='Small-searchterms']")).sendKeys("T-shirt");
		//driver.findElement(By.xpath("//input[@name='q' or @id='Small-searchterms']")).sendKeys("T-shirt");
		
		//xpath with text() method
		//InnerText and LinkText
		driver.get("https://company.cura.healthcare/en/");
		//driver.findElement(By.xpath("//a[text()='For Corporates']")).click();
		
		//innerText
		/*boolean text=driver.findElement(By.xpath("//h2[text()='On The Press']")).isDisplayed();
		System.out.println(text);
		String value=driver.findElement(By.xpath("//h2[text()='On The Press']")).getText();
		System.out.println(value);
		*/
		
		//no attribute only innertext
		
		
		//xpath with contains() and starts-with()
		//driver.findElement(By.xpath("//a[contains(@class,'btn-lg')]")).click();
		//driver.findElement(By.xpath("//a[contains(@class,'-lg')]")).click();
		//driver.findElement(By.xpath("//a[starts-with(@class,'btn-l')]")).click();
		
		//xpath with contains and text methods
		boolean isdis=driver.findElement(By.xpath("//a[contains(text(),'For')]")).isDisplayed();
		System.out.println(isdis);
		
		
		
		
		
		
		driver.quit();
	}

}
