package Day18;

import java.io.File;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class EnableExtensionAtRunTime {
public static void main(String[] args) {
		
		
		ChromeOptions option=new ChromeOptions();
		File file=new File("file path oe location");
		option.addExtensions(file);
		
		WebDriver driver=new ChromeDriver(option);
		
		driver.get("https://text-compare.com/");
		
	}
}
