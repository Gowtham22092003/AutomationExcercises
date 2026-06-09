package GenricPackage;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class BaseClass {

	

	protected WebDriver driver;
	public static ExtentReports extent;
	public static ExtentTest test;
	
	@BeforeSuite
	public void initReport() {
		
		
		ExtentSparkReporter reporter=new ExtentSparkReporter("test-output/AutomationExcercise.html");
		extent=new ExtentReports();
		extent.attachReporter(reporter);
	
				
	}

	
	@BeforeClass
	public void setup() {
		
		driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://automationexercise.com/products");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
		
	}
	
	@AfterClass
	public void tearDown() {
		
		driver.quit();
		
	}
	
	@AfterSuite
	public void flushReport() {
		
		extent.flush();
	}
}
