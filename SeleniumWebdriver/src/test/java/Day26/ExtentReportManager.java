package Day26;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportManager implements ITestListener{

	public ExtentSparkReporter sparkReporter;
	public ExtentReports extent;
	public ExtentTest test;
	
	public void onStart(ITestContext context) {
		
		sparkReporter=new ExtentSparkReporter("/Users/shash/eclipse-workspace/SeleniumWebdriver/reports/myReport.html");
		sparkReporter.config().setDocumentTitle("Automation Report");//Title of report
		sparkReporter.config().setReportName("Functional Testing"); //Name of report
		sparkReporter.config().setTheme(Theme.STANDARD); 
		
		extent=new ExtentReports();
		extent.attachReporter(sparkReporter);
		
		extent.setSystemInfo("Computer Name", "LocalHost");
		extent.setSystemInfo("environment", "QA");
		extent.setSystemInfo("Tester Name", "Vindya");
		extent.setSystemInfo("OS", "mac");
		extent.setSystemInfo("Browser name", "Chrome");
		
	}
	public void onTestSuccess(ITestResult result) {
		test=extent.createTest(result.getName()); //Create new entry in the report
		test.log(Status.PASS, "Test case passed is "+result.getName());//Update pass status 
	}
	
	public void onTestFailure(ITestResult result) {
		test=extent.createTest(result.getName()); //Create new entry in the report
		test.log(Status.FAIL, "Test case failed is "+result.getName());//Update fail status 
		test.log(Status.FAIL, "Test case failed cause is "+result.getThrowable());
	}
	
	public void onTestSkipped(ITestResult result) {
		test=extent.createTest(result.getName()); //Create new entry in the report
		test.log(Status.SKIP, "Test case skipped is "+result.getName());//Update pass status 
	}
	
	public void onFlush(ITestResult result) {
		extent.flush();
	}
}
