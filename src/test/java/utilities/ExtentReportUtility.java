package utilities;


	
	
	import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import testBase.BaseClass;

	public class ExtentReportUtility implements ITestListener{
		public ExtentSparkReporter sparkReporter;  // UI of the report
		public ExtentReports extent;  //populate common info on the report
		public ExtentTest test; // creating test case entries in the report and update status of the test methods

		
		String repName;
		public void onStart(ITestContext context) {
			
			/* SimpleDateFormat df=new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss");
			Date dt=new Date();
			String currentdatetimestamp=df.format(dt);
			*/
				
			String Timestamp=new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
			repName="Test-Report-"+Timestamp+".html"; 
			String reportDir = System.getProperty("user.dir") + "\\reports";
			
			sparkReporter = new ExtentSparkReporter(reportDir + "\\" + repName);
			
			sparkReporter.config().setDocumentTitle("Automation Report"); // TiTle of report
			sparkReporter.config().setReportName("Functional Testing"); // name of the report
			sparkReporter.config().setTheme(Theme.STANDARD);
			
			extent=new ExtentReports();
			extent.attachReporter(sparkReporter);
			
			extent.setSystemInfo("Application","open cart");
			extent.setSystemInfo("Environment","QA");
			extent.setSystemInfo("Module","Admin");
			extent.setSystemInfo("Sub-module","Customers");
			extent.setSystemInfo("User name",System.getProperty("user.name"));
			
			String os=context.getCurrentXmlTest().getParameter("os");
			extent.setSystemInfo("Oprating system","os");
			
			String browser=context.getCurrentXmlTest().getParameter("browser");
			extent.setSystemInfo("Browser","browser");
			
			List<String>Included_groups=context.getCurrentXmlTest().getIncludedGroups();
			if(!Included_groups.isEmpty())
				extent.setSystemInfo("Groups",Included_groups.toString());
			
						
		}


		public void onTestSuccess(ITestResult result) {
			
			test = extent.createTest(result.getTestClass().getName()); // create a new enty in the 
       test.assignCategory(result.getMethod().getGroups());
			test.log(Status.PASS,  result.getName()+"got succeessfully executed"); // update status p/f/s
			
		}

		public void onTestFailure(ITestResult result) {
			
			test = extent.createTest(result.getTestClass().getName()); // create a new enty in the 
		       test.assignCategory(result.getMethod().getGroups());
			test.log(Status.FAIL, result.getName()+"got failed");
			test.log(Status.FAIL,  result.getThrowable().getMessage());
			
			
			try {
				String path=new BaseClass().captureScreen(result.getName());
				test.addScreenCaptureFromPath(path);
			}
			catch(IOException e1)
			{
				e1.printStackTrace();
			}
						
		}

		public void onTestSkipped(ITestResult result) {

			test = extent.createTest(result.getTestClass().getName()); // create a new enty in the 
		       test.assignCategory(result.getMethod().getGroups());
			test.log(Status.SKIP,  result.getName()+"got skipped");
			test.log(Status.INFO,result.getThrowable().getMessage());
			
		}

		
		public void onFinish(ITestContext context) {
			
			extent.flush();
			String pathofextentreport=System.getProperty("user.dir")+"\\reports\\"+repName;
		File extentReport=new File(pathofextentreport);
		
		try {
			Desktop.getDesktop().browse(extentReport.toURI());
		}
		catch(IOException e2)
		{
			e2.printStackTrace();
		}
		
		}
	}

	
	


