package Day43;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class HardandSoftAssertation {
	
	//@Test
	void HardAsseration()
	{
		System.out.println("Testing....");
		System.out.println("Testing....");
		
		Assert.assertEquals(1, 2);
		
		System.out.println("Testing....");
		System.out.println("Testing....");
	}
	@Test
	void SoftAsseration()
	{
		System.out.println("Testing....");
		System.out.println("Testing....");
		
		SoftAssert sa=new SoftAssert();
		sa.assertEquals(1, 2);
		
		System.out.println("Testing....");
		System.out.println("Testing....");
		
		sa.assertAll();//mandatory 
	}

}
