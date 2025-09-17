package Day43;

import org.testng.annotations.*;

public class AllAnnotations {
	@BeforeSuite
	void bs()
	{
		System.out.println("This is before suite.....");
	}
	@AfterSuite
	void As()
	{
		System.out.println("This is After suite.....");
	}
	@BeforeTest
	void bt()
	{
		System.out.println("This is before Test method.....");
	}
	@AfterTest
	void at()
	{
		System.out.println("This is after Test method.....");
	}
	@BeforeClass
	void bc()
	{
		System.out.println("This is before Class method.....");
	}
	@AfterClass
	void ac()
	{
		System.out.println("This is after Class method.....");
	}
	@BeforeMethod
	void bm()
	{
		System.out.println("This is Before method.....");
	}
	@AfterMethod
	void am()
	{
		System.out.println("This is After method.....");
	}
    @Test(priority=1)
    void tm1()
    {
    	System.out.println("This is test method1.....");
    }
    @Test(priority=2)
    void tm2()
    {
    	System.out.println("This is test method2.....");
    }

}
