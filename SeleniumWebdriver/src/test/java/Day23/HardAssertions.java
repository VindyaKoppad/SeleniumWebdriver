package Day23;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertions {
	
	@Test
	void test() {
		
		//Assert.assertEquals("xyz", "xyz");//passed
		//Assert.assertEquals("xyz", "abc");//failed
		
		//Assert.assertEquals("123", 123);//Failed
		//Assert.assertEquals(123, 123);//Passed
		//Assert.assertEquals(123, 345);//Failed
		
		//Assert.assertNotEquals(123, 345);//Passed
		//Assert.assertNotEquals(123, 123);//Failed
		
		//Assert.assertTrue(true);//Passed
		//Assert.assertTrue(false);//Failed
		
		//Assert.assertFalse(false);//Passed
		//Assert.assertFalse(true);//Failed
		
		
		Assert.fail();//Failed
		
		
	}
	
	
}
