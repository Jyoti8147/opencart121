package Day41;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadingPropertiesfile {
	public static void main(String args[]) throws IOException {
		Properties protiesobj=new Properties();
		
		FileInputStream file=new FileInputStream(System.getProperty("user.dir")+ "//testdata//config.properties");
		
		protiesobj.load(file);
		
		
		String url=protiesobj.getProperty("appurl");
		String email=protiesobj.getProperty("email");
		String pwd=protiesobj.getProperty("password");
		String ordid=protiesobj.getProperty("orderid");
		String custid=protiesobj.getProperty("customerid");
		
		System.out.println(url+" " + email+" "+ pwd+" "+ ordid+" "+ custid);
	}

}
