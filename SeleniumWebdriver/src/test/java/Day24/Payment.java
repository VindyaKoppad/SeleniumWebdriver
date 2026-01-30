package Day24;

import org.testng.annotations.Test;

public class Payment {

	
	@Test(priority=1,groups= {"Sanity","Regression","Functional"})
	void paymentInrupees() {
		System.out.println(" Payment in rupees");
	}
	
	@Test(priority=2,groups= {"Sanity","Regression","Functional"})
	void paymentInDollers() {
		System.out.println("Payment In Dollers");
	}
	
}
