package Day21;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collection;
import java.util.Properties;
import java.util.Set;

public class ReadingPropertiesFile {

	public static void main(String[] args) throws IOException {
		
		//Location of properties file
		FileInputStream file=new FileInputStream("/Users/shash/eclipse-workspace/SeleniumWebdriver/testdata/config.properties");
		
		//Loading properties file
		Properties pobj=new Properties();
		pobj.load(file);
		
		//Reading data from properties file 
		String url=pobj.getProperty("appurl");
		String email=pobj.getProperty("email");
		String password=pobj.getProperty("password");
		String env=pobj.getProperty("env");
		String jira_id=pobj.getProperty("jira_id");
		
		System.out.println(url+" "+email+" "+password+" "+env+" "+jira_id);
		
		//Reading all the keys from properties file
		//Set<String> keys=pobj.stringPropertyNames();
		//System.out.println(keys);
		
		Set<Object> keys=pobj.keySet();
		System.out.println(keys);
		
		//Reading only values 
		Collection<Object> values=pobj.values();
		System.out.println(values);
		
		file.close();
		
		
	}

}
