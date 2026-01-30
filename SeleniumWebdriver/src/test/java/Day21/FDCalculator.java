package Day21;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

public class FDCalculator {
public static void main(String[] args) throws IOException, InterruptedException {
	
	WebDriver driver=new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://www.moneycontrol.com/fixed-income/calculator/state-bank-of-india-sbi/fixed-deposit-calculator-SBI-BSB001.html");;
	driver.manage().window().maximize();
	
	String file="/Users/shash/eclipse-workspace/SeleniumWebdriver/testdata/Book 1.xlsx";
	
	int rows=ExcelUtils.getRowCount(file,"Sheet1");
	
	for(int i=1;i<=rows;i++) {
		
		//1. Read the data from Excel 
		String principle=ExcelUtils.getCellData(file, "Sheet1", i, 0);
		String RTI=ExcelUtils.getCellData(file, "Sheet1", i, 1);
		String per1=ExcelUtils.getCellData(file, "Sheet1", i, 2);
		String per2=ExcelUtils.getCellData(file, "Sheet1", i, 3);
		String freq=ExcelUtils.getCellData(file, "Sheet1", i, 4);
		String exp_mvalue=ExcelUtils.getCellData(file, "Sheet1", i, 5);
		
		//2. Pass the above data into application 
		driver.findElement(By.id("principal")).sendKeys(principle);
		driver.findElement(By.id("interest")).sendKeys(RTI);
		driver.findElement(By.id("tenure")).sendKeys(per1);
		Select select=new Select(driver.findElement(By.id("tenurePeriod")));
		select.selectByVisibleText(per2);
		Select select1=new Select(driver.findElement(By.id("frequency")));
		select1.selectByVisibleText(freq);
		driver.findElement(By.xpath("//a[@onclick=\"return getfdMatVal(this);\"]")).click();
		
		//3. Validation 
		String act_mvalue=driver.findElement(By.xpath("//span[@id=\"resp_matval\"]//strong")).getText();
		if(Double.parseDouble(exp_mvalue)==Double.parseDouble(act_mvalue)) {
			System.out.println("Test Passed");
			ExcelUtils.setCellData(file, "Sheet1", i, 7, "Passed");
			ExcelUtils.fillGreenColor(file, "Sheet1", i, 7);
		}
		else {
			System.out.println("Test Failed");
			ExcelUtils.setCellData(file, "Sheet1", i, 7, "Failed");
			ExcelUtils.fillRedColor(file, "Sheet1", i, 7);
		}
		
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//a[@onclick=\"javascript:reset_fdcalcfrm();\"]")).click();
		
	}
	driver.quit();
	
}
}
