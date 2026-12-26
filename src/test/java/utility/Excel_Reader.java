package utility;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import Pojo.User;

public class Excel_Reader {

	public static Iterator<User> read_excel() {
		
		File excel_file=new File(System.getProperty("user.dir")+"/test_data/login_data.xlsx");
		XSSFWorkbook workbook;
		XSSFSheet sheet;
		Iterator<Row> row_iterator = null;
		List<User> user_list = null;
		Row row;
		Cell user_name;
		Cell password;
		User user;
		
		try {
			workbook = new XSSFWorkbook(excel_file);
			sheet = workbook.getSheet("login_data");
			row_iterator = sheet.iterator();
			user_list=new ArrayList<User>();
		} 
		
		catch (InvalidFormatException | IOException e)
		{
			e.printStackTrace();
		}
		
		row_iterator.next();//Skipping the column header
		
		while(row_iterator.hasNext())
		{
			row=row_iterator.next();
			user_name = row.getCell(0);
			password=row.getCell(1);
			
			user=new User(user_name.toString(),password.toString());
			user_list.add(user);	
		}
		
		return user_list.iterator();
	}

}
