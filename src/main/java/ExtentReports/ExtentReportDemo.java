package ExtentReports;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import io.github.bonigarcia.wdm.WebDriverManager;
public class ExtentReportDemo {

	ExtentReports extent;    //globally declared
	
	@BeforeMethod
	public void config() {
		
		//ExtentReports class and ExtentSparkReporter class
		String path= System.getProperty("user.dir")+ "//reports//index.html";
		ExtentSparkReporter reporter = new ExtentSparkReporter(path);
		reporter.config().setReportName("Web Automation Results");
		reporter.config().setDocumentTitle("Test Results");  
		
		extent = new ExtentReports();
		
		extent.attachReporter(reporter);
		extent.setSystemInfo("Tester", "Manjusha Burange");
	}
	
	@Test
	public void initialDemo() {
		
		ExtentTest test = extent.createTest("initialDemo"); 
		//when you createTest, there is one object automatically created for your complete test method. so we can catch that(test) object from the ExtentTest class.		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com");
		System.out.println(driver.getTitle());
		driver.close();
		test.fail("Result do not match");
		//test.addScreenCaptureFromBase64String("");  screenshot
	
		extent.flush();
	}
}
