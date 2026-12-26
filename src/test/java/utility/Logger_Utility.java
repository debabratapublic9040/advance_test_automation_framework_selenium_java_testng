package utility;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Logger_Utility {

	private Logger_Utility() {

	}

	public static Logger get_logger(Class<?> clazz) {
		Logger logger=null;
		if (logger == null) {
			logger = LogManager.getLogger(clazz);
		}
		return logger;
	}

}
