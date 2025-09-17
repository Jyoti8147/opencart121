package Day44;

import org.testng.annotations.Test;

public class GroupingDemo {
	
	@Test(priority=1, groups= {"sanity"})
	void loginByFacebook()
	{
		System.out.println("this is login by facebook...");
	}
	@Test(priority=2, groups= {"sanity"})
	void loginByEmail()
	{
		System.out.println("this is login by Email....");
	}
	@Test(priority=3, groups= {"sanity"})
	void loginByTwitter()
	{
		System.out.println("this is login by twitter....");
	}


}
