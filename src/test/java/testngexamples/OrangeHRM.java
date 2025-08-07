package testngexamples;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import utilities.SeleniumUtil;

public class OrangeHRM extends SeleniumUtil {
	WebDriver driver;

	@Test
	public void createPIM() {
		clickOnElement(driver.findElement(By.xpath("//span[text()=\"PIM\"]")));
		clickOnElement(driver.findElement(By.xpath("//button[@class=\"oxd-button oxd-button--medium oxd-button--secondary\"]")));
		typeRequiredText(driver.findElement(By.name("firstName")), getValueFromPropertyFile("firstname1"));
		typeRequiredText(driver.findElement(By.name("middleName")), getValueFromPropertyFile("middlename2"));
		typeRequiredText(driver.findElement(By.name("lastName")), getValueFromPropertyFile("lastname3"));
		clickOnElement(driver.findElement(By.xpath("//button[contains(@class,\"oxd-button--secondary orangehrm-left-space\")]")));
		System.out.println("PIM Record created successfully");
		
		setSleep(1000);
		clickOnElement(driver.findElement(By.xpath("//a[text()=\"Employee List\"]")));
		typeRequiredText(driver.findElement(By.xpath("(//input[@placeholder=\"Type for hints...\"])[1]")),getValueFromPropertyFile("firstname1"));
		clickOnElement(driver.findElement(By.xpath("//button[@type=\"submit\"]")));
		System.out.println("PIM Record searched successfully");
		 
	}

	@Test(priority = 1)
	public void updatePIM() {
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

	@Test(priority = 2)
	public void deletePIM() {
		clickOnElement(driver.findElement(By.xpath("//span[text()=\"PIM\"]")));
		clickOnElement(driver.findElement(By.xpath("(//button[@class=\"oxd-icon-button oxd-table-cell-action-space\"])[2]")));
		clickOnElement(driver.findElement(By.xpath("(//button[contains(@class,\"orangehrm-button-margin\")])[2]")));
		System.out.println("PIM Record deleted successfully");

	}

	@BeforeMethod(description = "Loged in successfully")
	public void loginIntoApp() {
		typeRequiredText(driver.findElement(By.xpath("//input[@name=\"username\"]")),getValueFromPropertyFile("username"));
		typeRequiredText(driver.findElement(By.xpath("//input[@name=\"password\"]")),getValueFromPropertyFile("password"));
		clickOnElement(driver.findElement(By.className("orangehrm-login-button")));
		System.out.println("Login successfully");
		
	}

	@AfterMethod(description = "Loged out successfully")
	public void logoutFromApp() {
		clickOnElement(driver.findElement(By.xpath("//p[@class=\"oxd-userdropdown-name\"]")));
		clickOnElement(driver.findElement(By.xpath("//a[text()=\"Logout\"]")));
		System.out.println("Logout successfully");

	}

	@BeforeTest
	public void openBrowser() {
		loadPropertyFile();
		driver = setup("Chrome", getValueFromPropertyFile("appURL1"));
	}

	@AfterTest
	public void closeBrowser() {
		driver.close();
	}

}
