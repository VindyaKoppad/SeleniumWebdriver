package Day17;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUpload {
public static void main(String[] args) {
	
	WebDriver driver=new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://davidwalsh.name/demo/multiple-file-upload.php");
	driver.manage().window().maximize();
	
	//1. single file upload
	/*driver.findElement(By.name("filesToUpload")).sendKeys("/Users/shash/Desktop/Screenshot 2025-11-17 at 2.27.42 PM.png");
	
	if(driver.findElement(By.xpath("//ul[@id=\"fileList\"]//li")).getText().equals("Screenshot 2025-11-17 at 2.27.42 PM.png"))
	{
		System.out.println("File uploaded successfully");
	}else {
		System.out.println("File upload failed");
	}
	
	*/
	//2. Multiple file upload
	String file1="/Users/shash/Desktop/Screenshot 2025-11-17 at 2.27.42 PM.png";
	String file2="/Users/shash/Desktop/Screenshot 2025-11-20 at 2.09.24 PM.png";
	driver.findElement(By.name("filesToUpload")).sendKeys(file1+"\n"+file2);
	int totalfiles=driver.findElements(By.xpath("//ul[@id=\"fileList\"]//li")).size();
	if(totalfiles==2)
	{
		System.out.println("All Files uploaded successfully");
	}else {
		System.out.println("Files are not uploaded or incorrect file uploaded");
	}
	
	
}
}
