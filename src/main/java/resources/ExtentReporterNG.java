package resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporterNG {
	
	//static method, so that getReportObject() method can be directly accessed using class
	public static ExtentReports getReportObject()
	{
		String path = System.getProperty("user.dir")+"\\reports\\index.html";
		//--> ExtentSparkReporter: reports metadata i.e name, title, how u want report html? spark?
		ExtentSparkReporter reporter = new ExtentSparkReporter(path);
		reporter.config().setReportName("Web Automation Results");
		reporter.config().setDocumentTitle("Test Results");
		
		// --> ExtentReports class: drives all reporting execution
		ExtentReports extent = new ExtentReports();//using this extent object create entries for test
		extent.attachReporter(reporter);//main class will have knowledge about reporter object
		extent.setSystemInfo("Tester", "gauri");//information
		extent.createTest(path);
		return extent;
	}

}
