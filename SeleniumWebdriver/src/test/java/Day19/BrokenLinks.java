package Day19;

import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrokenLinks {
public static void main(String[] args) {
	
	/*
	 * 1. Link href="xyz.com";
	 * 2. xyz.com --> server --> status code
	 * 3. status code>=400 broken link
	 * status code <400 not a broken link
	 */
	WebDriver driver=new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("http://www.deadlinkcity.com/");
	driver.manage().window().maximize();
	
	List<WebElement> links=driver.findElements(By.tagName("a"));
	System.out.println("total number of links "+links);
	
	int brokenlinks=0;
	for(WebElement link:links) {
		String linkattValue=link.getAttribute("href");
		if(linkattValue==null || linkattValue.isEmpty()) {
			System.out.println("Link attribute is null or empty, so no possible to check ");
			continue;
			
		}
		//hit url to the server
		try {
			//convert url from String to URL format
			URL linkURL=new URL(linkattValue);
			//Open the Connection to server
			HttpURLConnection conn=(HttpURLConnection) linkURL.openConnection();
			//Send the request
			conn.connect();
			if(conn.getResponseCode()>=400) {
				System.out.println(linkattValue+" Broken link");
				brokenlinks++;
			}
			else {
				System.out.println(linkattValue+" Not broken link");
			}
			
			}
			catch(Exception e) {
			
			}
		
	}
	System.out.println("Number of broken links"+brokenlinks); //42
	
}
}
