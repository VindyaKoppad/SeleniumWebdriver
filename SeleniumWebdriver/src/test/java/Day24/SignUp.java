package Day24;

import org.testng.annotations.Test;

public class SignUp {

	@Test(priority=1,groups= {"Regression"})
	void sgnUpByEmail() {
		System.out.println("SignUp by Email");
	}
	
	@Test(priority=2,groups= {"Regression"})
	void signUpByFacebook() {
		System.out.println("SignUp by Facebook");
	}
	
	@Test(priority=3,groups= {"Regression"})
	void signUpBytwitter() {
		System.out.println("SignUp by Twitter");
	}
	
}
