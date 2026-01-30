package Day23;

import static org.testng.Assert.assertTrue;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Assertions {
	
	@Test
	void test() {
		
		String exp_title="Opencart";
		String act_title="Opencart";
		/*
		if(exp_title.equals(act_title)) {
			System.out.println("Test passed");
		}
		else {
			System.out.println("Test failed");
		}
		*/
		
		//Assert.assertEquals(exp_title, act_title);
		
		
		if(exp_title.equals(act_title)) {
			System.out.println("Test passed");
			Assert.assertTrue(true);
		}
		else {
			System.out.println("Test failed");
			Assert.assertTrue(false);
		}
		
		
		
		
	}
	
	
}
