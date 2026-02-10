package base;

import java.lang.reflect.Method;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;

import utils.ExtentReportManager;

public class BaseTest {

	protected WebDriver driver;
	protected static ExtentReports extent;
	protected ExtentTest test;

	private static final Logger log = LogManager.getLogger(BaseTest.class);

	@BeforeSuite
	public void setupReport() {
		extent = ExtentReportManager.getReportInstance();
	}

	@AfterSuite
	public void teardownReport() {
		if (extent != null) {
			extent.flush();
		}
	}

	@BeforeMethod
	public void setUp(Method method) {

		log.info("Starting WebDriver...");
		driver = new ChromeDriver();
		driver.manage().window().maximize();

		if (extent != null) {
			test = extent.createTest(method.getName());
		}

		log.info("Navigate to URL...");
		driver.get("https://admin-demo.nopcommerce.com/login?returnUrl=%2Fadmin%2F");
	}

	@AfterMethod
	public void tearDown(ITestResult result) {

		if (result.getStatus() == ITestResult.FAILURE) {

			String screenshotName = result.getName();
			String screenshotPath = ExtentReportManager.captureScreenshot(driver, screenshotName);

			if (test != null && screenshotPath != null) {
				test.fail("Test Failed.. Check Screenshot",
						MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
			}
		}

		if (driver != null) {
			log.info("Closing Browser...");
			driver.quit();
		}
	}
}
