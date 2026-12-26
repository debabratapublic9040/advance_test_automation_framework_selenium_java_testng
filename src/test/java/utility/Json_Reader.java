package utility;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import com.google.gson.Gson;

import Pojo.Config;
import Pojo.Credentials;
import Pojo.Environment;
import Pojo.User;

public class Json_Reader {

	public static Environment read_json()  {
		File json_file=new File(System.getProperty("user.dir")+"/config/config.json");
		FileReader json_file_reader = null;
		
		try 
		{
			json_file_reader = new FileReader(json_file);
		} 
		
		catch (FileNotFoundException e) 
		{
			e.printStackTrace();
		}
		
		Gson gson=new Gson();
		Config config=gson.fromJson(json_file_reader, Config.class);
		Environment environment=config.getEnvironment().get("QA");
		
		return environment;
	}
	
	public static Iterator<Object[]> read_login_data_from_json() {
	    File jsonTestDataFile = new File(System.getProperty("user.dir") + "/test_data/login_data.json");
	    FileReader jsonDataReader;
	    Credentials credentials;
	    List<Object[]> dataToReturn;

	    try 
	    {
	    	jsonDataReader = new FileReader(jsonTestDataFile);
	        Gson gson = new Gson();
	        credentials = gson.fromJson(jsonDataReader,Credentials.class);
            dataToReturn = new ArrayList<>();

	        for (User user : credentials.getData()) 
	        {
	            dataToReturn.add(new Object[] { user });
	        }

	        return dataToReturn.iterator();
	    } 
	    
	    catch (Exception e) 
	    {
	        throw new RuntimeException("Unable to read login test data from: "+ jsonTestDataFile.getAbsolutePath(),e);
	    }
	}

}
