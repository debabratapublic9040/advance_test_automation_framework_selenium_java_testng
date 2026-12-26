package utility;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvValidationException;

import Pojo.User;

public class CSV_Reader {
	
	public static Iterator<User> read_csv() {
		
		File json_file=new File(System.getProperty("user.dir")+"/test_data/login_data.csv");
		FileReader csv_file_reader = null;
		CSVReader csv_reader;
		String[] csv_row;
		User user;
		List<User> user_list=null;
		try 
		{
			csv_file_reader = new FileReader(json_file);
			csv_reader=new CSVReader(csv_file_reader);
			csv_row=csv_reader.readNext();// this one we have used to ignore the csv header
			user_list=new ArrayList<User>();
			while((csv_row=csv_reader.readNext())!=null)
			{
				user=new User(csv_row[0],csv_row[1]);
				user_list.add(user);
			}
			
		} 
		catch (FileNotFoundException e) 
		{
			e.printStackTrace();
		}
		
		catch (CsvValidationException | IOException e) 
		{
			e.printStackTrace();
		}
		
		return user_list.iterator();
	}

}
