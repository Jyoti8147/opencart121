package Day44;

import org.testng.annotations.Test;

public class Singuptests {
	@Test(priority=1, groups= {"regrassion"})
	void SignupByFacebook()
	{
		System.out.println("this is login by facebook...");
	}
	@Test(priority=2, groups= {"regrassion"})
	void SignupByEmail()
	{
		System.out.println("this is login by Email...");
	}
	@Test(priority=3, groups= {"regrassion"})
	void SignupByTwitter()
	{
		System.out.println("this is login by twitter...");
	}


}
