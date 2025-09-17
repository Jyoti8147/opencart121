package Day42;

import org.testng.annotations.Test;

public class Firstclassprogram {
	/* 
	 open app
	 login
	 logout
	 */
	@Test(priority=100)
	void Openapp()
	{
		System.out.println("Open the appilcation.....");
	}
	@Test(priority=10)
	void login()
	{
		System.out.println("login to the appilcation.....");
	}
	@Test(priority=30)
	void logout()
	{
		System.out.println("logout from appilcation.....");
	}



}
