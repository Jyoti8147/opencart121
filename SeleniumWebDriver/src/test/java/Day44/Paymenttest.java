package Day44;

import org.testng.annotations.Test;

public class Paymenttest {
      @Test(priority=1, groups={"sanity","regrassion","functional"})
      void paymentinRupees()
      {
    	  System.out.println("payment i Rupees...");
      }
      @Test(priority=2, groups={"sanity","regrassion","functional"})
      void paymentinDallor()
      {
    	  System.out.println("payment i Doller...");
      }
}
