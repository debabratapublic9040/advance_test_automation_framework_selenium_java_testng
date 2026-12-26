package utility;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Date_Time_Stamp_Utility {

	private Date_Time_Stamp_Utility() {
		
		}

	public static String get_timestamp() {

		return LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));

	}
	
}

