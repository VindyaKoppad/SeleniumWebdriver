package Day23;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class AnnotationDemo2 {

	@BeforeClass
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
	
	@AfterClass
	void logout() {
		System.out.println("logout");
	}
	
	
}
