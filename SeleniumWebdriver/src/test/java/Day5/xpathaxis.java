package Day5;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpathaxis {
	public static void main(String[] args) {
		//https://money.rediff.com/gainers/bse/daily/groupa
		
		//---Practice all xpath axis-----
		WebDriver driver= new ChromeDriver();
		driver.get("https://money.rediff.com/gainers/bse/daily/groupa");
		driver.manage().window().maximize();
		
		//self
		//driver.findElement(By.linkText("Adani Enterprises")).click();
		//driver.findElement(By.xpath("//input[@name=\"srchword\"]")).sendKeys("Adani");
		//boolean displaystatus=driver.findElement(By.xpath("//a[text()=\"Adani Enterprises\"]")).isDisplayed();
		//System.out.println(displaystatus);
		
		//parent
		//String text=driver.findElement(By.xpath("//a[text()=\"Adani Enterprises\"]/parent::td")).getText();
		//System.out.println(text);
		
		//ancestor
		//String text1=driver.findElement(By.xpath("//a[text()=\"Adani Enterprises\"]/ancestor::tr")).getText();
		//System.out.println(text1);
	
		//child
		//String text2=driver.findElement(By.xpath("//h1[@class=\"pagehd\"]/child::span[2]/child::a")).getText();
		//System.out.println(text2);
		
		//descendant
		//String text3=driver.findElement(By.xpath("//h1[@class=\"pagehd\"]/descendant::a")).getText();
		//System.out.println(text3);
		//driver.findElement(By.xpath("//h1[@class=\"pagehd\"]/descendant::a")).click();
		
		//preceding
		//following
		//preceding-sibling
		//boolean status=driver.findElement(By.xpath("//input[@type=\"hidden\"]/preceding-sibling::div[2]")).isEnabled();
		//System.out.println(status);
		
		//following-sibling
		String text=driver.findElement(By.xpath("//td[@class=\"alignC\"]/following-sibling::td")).getText();
		System.out.println(text);
	}

}
