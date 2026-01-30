package Day23;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AllAnnotations {
	
	@BeforeSuite
	void bs() {
		System.out.println("Before Suite");
	}
	@AfterSuite
	void as() {
		System.out.println("After Suite");
	}
	@BeforeTest
	void bt() {
		System.out.println("Before test");
	}
	@AfterTest
	void at() {
		System.out.println("After test");
	}
	@BeforeClass
	void bc() {
		System.out.println("Before class");
	}
	@AfterClass
	void ac() {
		System.out.println("After class");
	}
	@BeforeMethod
	void bm() {
		System.out.println("Before method");
	}
	@AfterMethod
	void am() {
		System.out.println("After method");
	}
	@Test
	void test1() {
		System.out.println("Test method 1");
	}
	@Test
	void test2() {
		System.out.println("Test Method 2");
	}
	
}
