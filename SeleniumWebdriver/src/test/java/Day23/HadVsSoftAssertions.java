package Day23;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class HadVsSoftAssertions {
	
	@Test
	/*void hardassertions() {
		
		System.out.println("Test1...");
		System.out.println("Test2..");
		
		Assert.assertEquals(1, 2);
		
		System.out.println("Test3..");
		System.out.println("Test4..");
		
	}
	*/
	
	void softassertions() {
		
		System.out.println("Test1...");
		System.out.println("Test2..");
		
		SoftAssert sa=new SoftAssert(); //Soft assert object
		sa.assertEquals(1, 2); //Soft Assert
		
		System.out.println("Test3..");
		System.out.println("Test4..");
		
		sa.assertAll();
		
	}
	
}
