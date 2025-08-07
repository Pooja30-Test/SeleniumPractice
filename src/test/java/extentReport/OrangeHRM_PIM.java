package extentReport;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

import utilities.SeleniumUtil;

public class OrangeHRM_PIM extends SeleniumUtil {

	ExtentReports extentReports;
	ExtentTest extentTest;
	boolean result;
	
	@BeforeClass
	public void precondition() {
		extentReports=new ExtentReports(".\\ExtentReport\\OrangeHrmPIM.html");
		extentReports.addSystemInfo("Hostname","Pooja");
		extentReports.addSystemInfo("Environment","Dev");
		extentReports.addSystemInfo("Username","Pooja QA");
	}
	
	@BeforeMethod
	public void startUp() {
		//setup
		loadPropertyFile();
		driver = setup("Chrome", getValueFromPropertyFile("appURL1"));
		//login
		typeRequiredText(driver.findElement(By.xpath("//input[@name=\"username\"]")),getValueFromPropertyFile("username"));
		typeRequiredText(driver.findElement(By.xpath("//input[@name=\"password\"]")),getValueFromPropertyFile("password"));
		clickOnElement(driver.findElement(By.className("orangehrm-login-button")));
		String actualURL = driver.getCurrentUrl();
		String expectedURL = "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
		Assert.assertEquals(actualURL, expectedURL);
		System.out.println("Login successfully");
		//navigate to Orange HRM PIM page
		clickOnElement(driver.findElement(By.xpath("//span[text()=\"PIM\"]")));		
	}
	
	@Test(priority=1)
	public void testPimCreation() {
		extentTest=extentReports.startTest("OrangrHRM_PIM_Creation");
		//Code to create PIM and validate
		clickOnElement(driver.findElement(By.xpath("//button[@class=\"oxd-button oxd-button--medium oxd-button--secondary\"]")));
		typeRequiredText(driver.findElement(By.name("firstName")), getValueFromPropertyFile("firstname1"));
		typeRequiredText(driver.findElement(By.name("middleName")), getValueFromPropertyFile("middlename2"));
		typeRequiredText(driver.findElement(By.name("lastName")), getValueFromPropertyFile("lastname3"));
		driver.findElement(By.xpath("(//input[contains(@class,\"oxd-input\")])[5]")).sendKeys(Keys.chord(Keys.CONTROL,"a"),Keys.chord(Keys.CONTROL,"x"));
		typeRequiredText(driver.findElement(By.xpath("(//input[contains(@class,\"oxd-input\")])[5]")), "4551");
		clickOnElement(driver.findElement(By.xpath("//button[contains(@class,\"oxd-button--secondary orangehrm-left-space\")]")));
		System.out.println("PIM Record created successfully");
	}	
	
	@Test(priority=2)
	public void testPimUpdate() {
		extentTest=extentReports.startTest("OrangrHRM_PIM_Update");
		//Code to update PIM and validate
		clickOnElement(driver.findElement(By.xpath("//span[text()=\"PIM\"]")));
		clickOnElement(driver.findElement(By.xpath("(//button[@class=\"oxd-icon-button oxd-table-cell-action-space\"])[1]")));
		setSleep(1000);
		scrollToElement(driver.findElement(By.xpath("//label[text()=\"Gender\"]")));
		selectRadioButton(driver.findElement(By.xpath("//div[@class=\"--gender-grouped-field\"]")), "2");
		clickOnElement(driver.findElement(By.xpath("(//button[@type=\"submit\"])[1]")));
		setSleep(1000);
		clickOnElement(driver.findElement(By.xpath("//a[text()=\"Employee List\"]")));
		System.out.println("PIM Record updated successfully");
	}	
	
	@Test(priority=3)
	public void testPimDelete() {
		extentTest=extentReports.startTest("OrangrHRM_PIM_Delete");
		//Code to delete PIM and validate
		clickOnElement(driver.findElement(By.xpath("//span[text()=\"PIM\"]")));
		clickOnElement(driver.findElement(By.xpath("(//button[@class=\"oxd-icon-button oxd-table-cell-action-space\"])[2]")));
		clickOnElement(driver.findElement(By.xpath("(//button[contains(@class,\"orangehrm-button-margin\")])[2]")));
		System.out.println("PIM Record deleted successfully");
	}
	
	@AfterMethod
	public void tearDown(ITestResult result) {		
		if(result.getStatus() == ITestResult.FAILURE){
			extentTest.log(LogStatus.FAIL, "Test Case Failed is "+result.getName());
			extentTest.log(LogStatus.FAIL,extentTest.addScreenCapture(screenShot(driver)), "Test Case Failed is "+result.getThrowable());
		}else if(result.getStatus() == ITestResult.SKIP){
			extentTest.log(LogStatus.SKIP, "Test Case Skipped is "+result.getName());
		}else if(result.getStatus() == ITestResult.SUCCESS){
			extentTest.log(LogStatus.PASS,extentTest.addScreenCapture(screenShot(driver)), "Test Case pass is "+result.getName());
		}
		extentReports.endTest(extentTest);
	}
	
	@AfterClass
	public void postcondition() {		
		
		extentReports.flush();
	}
	
	public static String screenShot(WebDriver driver) {
		File scrFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		File Dest = new File("src/../BStackImages/" + System.currentTimeMillis()+ ".png");
		String errflpath = Dest.getAbsolutePath();
		try {
			FileUtils.copyFile(scrFile, Dest);
		} catch (IOException e) {
			e.printStackTrace();
		}
		return errflpath;
		}
}