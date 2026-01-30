package Day23;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AnnotationsDemo1 {
	
	@BeforeMethod
	void login() {
		System.out.println("Login");
	}
	
	@Test(priority=1)
	void search() {
		System.out.println("Search");
	}
	
	@Test(priority=2)
	void Advancesearch() {
		System.out.println("Advance search");
	}
	
	@AfterMethod
	void logout() {
		System.out.println("logout");
	}
	
	
	
	
}
