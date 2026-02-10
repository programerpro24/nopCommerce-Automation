package tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import utils.ExcelUtils;
import utils.ExtentReportManager;

import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LoginTest extends BaseTest {
	
	@DataProvider(name="LoginData")
	public Object[][] getLoginData() throws IOException {

	    String filePath = System.getProperty("user.dir") + "/testdata/TestData.xlsx";
	    ExcelUtils.loadExcel(filePath, "Sheet1");

	    int rowCount = ExcelUtils.getRowCount();
	    Object[][] data = new Object[rowCount - 1][2];

	    for (int i = 1; i < rowCount; i++) {

	        data[i - 1][0] = ExcelUtils.getCellData(i, 0); // Username
	        data[i - 1][1] = ExcelUtils.getCellData(i, 1); // Password
	    }

	    ExcelUtils.closeExcel();
	    return data;
	}
	
	
	@DataProvider(name="LoginData2")
	public Object[][] getData() {

	    return new Object[][] {
	        {"user1", "pass1"},
	        {"user2", "pass2"},
	        {"user3", "pass3"},
	        {"user4", "pass4"},
	        {"user5", "pass5"},
	        {"user6", "pass6"}
	    };
	}


	private static final Logger log = LogManager.getLogger(LoginTest.class);

	//@Test(dataProvider="LoginData2"

	@Test
	@Parameters({"username", "password"})
	public void loginTest(String username, String password) {

		log.info("Starting login test...");
		test = ExtentReportManager.createTest("Login Test");

		test.info("Navigating to URL...");
		LoginPage loginPage = new LoginPage(driver);

		log.info("Adding credentials...");
		test.info("Adding credentials...");
//		loginPage.enterUsername("admin@yourstore.com");
//		loginPage.enterPassword("admin");
		
		loginPage.enterUsername(username);
		loginPage.enterPassword(password);


		test.info("Click to login button...");
		loginPage.clickLogin();

		System.out.println("The title of the page is : " + driver.getTitle());

		log.info("Verifying Page Title...");
		test.info("Verifying page title...");
        Assert.assertEquals(driver.getTitle(), "Just a moment...");

		test.pass("Login Successful...");
	}
}
