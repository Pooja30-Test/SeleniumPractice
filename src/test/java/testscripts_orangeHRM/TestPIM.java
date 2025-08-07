package testscripts_orangeHRM;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import utilities.SeleniumUtil;
import webpages_orangeHRM.AddEmployeePage;
import webpages_orangeHRM.HomePage;
import webpages_orangeHRM.LoginPage;
import webpages_orangeHRM.PersonalDetailsPage;
import webpages_orangeHRM.PIMHomePage;

public class TestPIM extends SeleniumUtil{
	WebDriver driver;
	LoginPage getLoginPage;
	HomePage getHomePage;
	PIMHomePage getPimHomePage;
	PersonalDetailsPage getPersonalDetailsPage;
	AddEmployeePage getAddEmployeePage;
	@BeforeTest
	public void openBrowser() {
		driver=setup("chrome", "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}

	@BeforeMethod
	public void precondition() {
		//initialize all required page
		getLoginPage=new LoginPage(driver);
		getHomePage=new HomePage(driver);
		getPimHomePage=new PIMHomePage(driver);
		getPersonalDetailsPage=new PersonalDetailsPage(driver);
		getAddEmployeePage=new AddEmployeePage(driver);
		//login into OrangeHRM application
		getLoginPage.loginIntoOrangeHrm("Admin", "admin123");
		//navigate to PIM page
		getHomePage.clickOnPIM();
	}
	
	@Test(priority=1)
	public void testPIM_Creation() {
		//click on Add button
		getPimHomePage.clickOnAddButton();
		//fill employee details and save it
		getAddEmployeePage.createEmployee("Mobile", "Lead", 12345);
		//navigate to PIM home page
		getHomePage.clickOnPIM();
		//search for newly created employee
		getPimHomePage.searchCreatedEmployee(12345);
		//compare search result
		String acutalMsg=getPimHomePage.getSearchResultMsg();
		String expectedMsg="(1) Record Found";
		Assert.assertEquals(acutalMsg, expectedMsg);
	}
	
	@Test(priority=2,dependsOnMethods = "testPIM_Creation")
	public void testPIM_Update() {
		System.out.println("**********testPIM_Update*******************");
		getHomePage.clickOnPIM();
		getPimHomePage.editCreatedEmployee("QA Engineer");
		getPersonalDetailsPage.updatePIM();
	}
	
	@Test(priority=3,dependsOnMethods = "testPIM_Creation")
	public void testPIM_Delete() {
		//navigate to PIM home page
		getHomePage.clickOnPIM();
		getPimHomePage=new PIMHomePage(driver);
		//search for newly created employee
		getPimHomePage.searchCreatedEmployee(12345);
		//select checkbox and delete it
		getPimHomePage.deleteCreatedEmployee();
		//validate search result
		String acutalMsg=getPimHomePage.getSearchResultMsg();
		String expectedMsg="No Records Found";
		Assert.assertEquals(acutalMsg, expectedMsg);
	}
	
	@AfterMethod
	public void postcondition() {
		getHomePage.logoutFromHrm();
	}
	
	@AfterTest
	public void closeBrowser() {
		driver.close();
	}
}