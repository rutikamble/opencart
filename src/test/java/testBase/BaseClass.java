package testBase;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
//import org.apache.logging.log4j.core.Logger;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {
	public static WebDriver driver;
	
	public Logger logger;
	public Properties p;
	
	
	@BeforeClass(groups= {"sanity","regression","master"})
	@Parameters({"os","browser"})
	public void setup(String os,String br) throws IOException
	
	
	
	
	{
		//loading config.properties
		
		
		
		p=new Properties();
		p.load(getClass()
	            .getClassLoader()
	            .getResourceAsStream("config.properties"));
		
		System.out.println(p.getProperty("appURL"));
		logger=LogManager.getLogger(this.getClass());
		
		switch(br.toLowerCase())
		{
		case "chrome": driver=new ChromeDriver(); break;
		case "edge": driver=new EdgeDriver(); break;
		case "firefox": driver=new FirefoxDriver(); break;
		}
		
		
		
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		String url = p.getProperty("appURL").replace("\"", "").trim();
		driver.get(url);
		
		
		
		driver.manage().window().maximize();
		
		
		
		
	}
	
	@AfterClass(groups= {"sanity","regression","master"})
	public void teardown()
	{
		driver.quit();
	}
	
	
	public String randomString()
	{
		String genst=RandomStringUtils.randomAlphabetic(6);
		return genst;
	}
	public String randomNumber()
	{
		String genn=RandomStringUtils.randomNumeric(10);
		return genn;
	}
	public String randomalphanumeric()
	{
		String genst1=RandomStringUtils.randomAlphabetic(6);
		String genn2=RandomStringUtils.randomNumeric(2);
		return genst1+"!"+genn2 ;
	}

	public String captureScreen(String tname)throws IOException {
		String timestamp=new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
		TakesScreenshot takesscreenshot=(TakesScreenshot)driver;
		File sourceFile=takesscreenshot.getScreenshotAs(OutputType.FILE);
		
		String Targetfilepath=System.getProperty("user.dir")+"\\screenshots\\"+tname+"-"+timestamp+".jpg";
				File targetFile=new File(Targetfilepath);
		
		sourceFile.renameTo(targetFile);
		return Targetfilepath;
		
		// TODO Auto-generated method stub
		
	}

}
