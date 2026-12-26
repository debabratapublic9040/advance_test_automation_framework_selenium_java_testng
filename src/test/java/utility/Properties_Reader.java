package utility;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

import org.apache.logging.log4j.Logger;

import constants.Env;

public class Properties_Reader {

	private static Logger logger =
			Logger_Utility.get_logger(Properties_Reader.class);

	public static String get_property(Env env, String key) {

		logger.info("Reading property '{}' from environment '{}'",key,env);
		File properties_file = new File(System.getProperty("user.dir") + "/config/" + env + ".config");
        logger.info("Loading configuration file : {}", properties_file.getAbsolutePath());
        FileReader file_reader;
		Properties properties = new Properties();
		
		try 
		{
			file_reader = new FileReader(properties_file);
			properties.load(file_reader);
			logger.info("Configuration file loaded successfully");
		}
		catch (IOException e) 
		{
			logger.error("Failed to load configuration file : {}",e.getMessage());
            e.printStackTrace();
		}
		String value = properties.getProperty(key.toUpperCase());
		logger.info("Property '{}' value retrieved successfully",key);

		return value;
	}
}
