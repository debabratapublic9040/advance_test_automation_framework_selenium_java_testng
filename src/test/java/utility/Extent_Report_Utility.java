package utility;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class Extent_Report_Utility {
	
	private static ExtentReports extent_reports;
	private static ThreadLocal<ExtentTest> extent_test=new ThreadLocal<ExtentTest>();
	
	public static void setup_spark_reporter(String report_name)
	{
		ExtentSparkReporter extent_spart_reporter=new ExtentSparkReporter
				(System.getProperty("user.dir")+
				"//reports//"+"automation_report_"+report_name+".html");
		extent_reports=new ExtentReports();	
		extent_reports.attachReporter(extent_spart_reporter);
	}
	
	public static void  create_extent_test(String test_name)
	{
		ExtentTest test=extent_reports.createTest(test_name);
		extent_test.set(test);
	}
	
	public static ExtentTest get_test()
	{
		return extent_test.get();
	}
	
	public static void flux_report()
	{
		extent_reports.flush();
	}

}
