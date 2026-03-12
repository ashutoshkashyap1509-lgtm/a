package rahulshettyacademy.resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentTestNG {
	
	public static ExtentReports getReportObject() {
		
		String path = System.getProperty("user.dir") + "//Reports//index.html";
		ExtentSparkReporter report = new ExtentSparkReporter(path);
		report.config().setReportName("Ashutosh Report");
		report.config().setDocumentTitle("Forst Extent Report");
		
		ExtentReports extent = new ExtentReports();
		extent.attachReporter(report);
		extent.setSystemInfo("Tester", "Ashutosh Kashyap");
		return extent;
		
	}
	
}
