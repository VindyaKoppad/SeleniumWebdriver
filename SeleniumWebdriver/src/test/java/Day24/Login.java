package Day24;

import org.testng.annotations.Test;

public class Login {
	
	@Test(priority=1,groups= {"Sanity"})
	void loginByEmail() {
		System.out.println("Login by Email");
	}
	
	@Test(priority=2,groups= {"Sanity"})
	void loginByFacebook() {
		System.out.println("Login by Facebook");
	}
	
	@Test(priority=3,groups= {"Sanity"})
	void loginBytwitter() {
		System.out.println("Login by Twitter");
	}
	
}
