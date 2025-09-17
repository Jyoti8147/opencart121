package Day43;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
/*
 login
 search
 advance search
 logout
 */
public class NewTestprogram {
 
	@BeforeClass
    void login () 
    {
		System.out.println("This is login....");
		
    }
	@AfterClass
	void logout()
	{
		System.out.println("This is logout....");
	}
	
	@Test(priority=1)
	void Search()
	{
		System.out.println("This is Search....");
	}
	@Test(priority=2)
	void AdancedSearch1()
	{
		System.out.println("This is advancesearch....");
	}
	
	
}
