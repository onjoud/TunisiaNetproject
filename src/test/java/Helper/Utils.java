package Helper;

import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Properties;

public class Utils {
	
	public static String getproprety (String proprety) throws Exception {
		
		InputStream input = new FileInputStream("src/test/resources/Proprietes/proprietes");
		
		Properties properties = new Properties();
		
		properties.load(input);
		
		return(properties.getProperty(proprety));
	}

}
