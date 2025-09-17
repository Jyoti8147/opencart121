package Day46;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ListenerClass implements ITestListener{
	
	public void onStart(ITestContext context) {
		System.out.println("This is on Start....");
	   
	  }
	 public void onTestStart(ITestResult result) {
		 System.out.println("This is on TestStart....");
		  }
	 public void onTestSuccess(ITestResult result) {
		 System.out.println("This is on TestSuccess....");
		  }
	 public void onTestFailure(ITestResult result) {
		 System.out.println("This is on TestFailure....");
		    
		  }
	 public void onTestSkipped(ITestResult result) {
		 System.out.println("This is on TestSkipped....");
		   
		  }
}
