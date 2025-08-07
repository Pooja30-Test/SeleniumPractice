package testngexamples;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import utilities.SeleniumUtil;

public class Tricentis extends SeleniumUtil {
	
	WebDriver driver;
	 @Test(priority = 3)
	  public void placeOrder() {
		 System.out.println("validate billing info is correct");
		 getTextFromElement(driver.findElement(By.xpath("//ul[@class=\"billing-info\"]")));
		 System.out.println("Validate shipping info is correct");
		 getTextFromElement(driver.findElement(By.xpath("//ul[@class=\"shipping-info\"]")));
		 System.out.println("Validate product per unit price shown");
		 isElementExist(driver.findElement(By.xpath("//span[@class=\"product-unit-price\"]")));
		 System.out.println("Validate product total quantity shown");
		 isElementExist(driver.findElement(By.xpath("//td[@class=\"qty nobr\"]")));
		 System.out.println("Validate product total price shown");
		 isElementExist(driver.findElement(By.xpath("//span[@class=\"product-subtotal\"]")));
		 clickOnElement(driver.findElement(By.xpath("//input[@onclick=\"ConfirmOrder.save()\"]")));
		 System.out.println("Validate 'Your order has been successfully processed!' message shown"+isElementExist(driver.findElement(By.xpath("//div[@class=\"title\"]/strong"))));
		 clickOnElement(driver.findElement(By.xpath("//input[@onclick=\"setLocation('/')\"]")));		 
	  }
	 
	  @Test(priority = 2)
	  public void addAddressAndSelectPaymentOption() {
		  clickOnElement(driver.findElement(By.className("ico-cart")));
		  System.out.println("Validate billing address already selected" +isElementExist(driver.findElement(By.className("product-name"))));
		  clickOnElement(driver.findElement(By.xpath("//input[@onclick=\"Billing.save()\"]")));
		  clickOnElement(driver.findElement(By.xpath("//input[@onclick=\"Shipping.save()\"]")));
		  System.out.println("Radio button is selected with 'Ground (0.00)' option"+isElementExist(driver.findElement(By.xpath("//input[@id=\"shippingoption_0\"]"))));
		  clickOnElement(driver.findElement(By.xpath("//input[@onclick=\"ShippingMethod.save()\"]")));
		  System.out.println("Validate cash on delivery option is selected"+isElementExist(driver.findElement(By.xpath("//input[@id=\"paymentmethod_0\"]"))));
		  clickOnElement(driver.findElement(By.xpath("//input[@onclick=\"PaymentMethod.save()\"]")));
		  System.out.println("Validate 'You will pay by COD' message is shown"+isElementExist(driver.findElement(By.xpath("//p[contains(text(),'COD')]"))));
		  clickOnElement(driver.findElement(By.xpath("//input[@onclick=\"PaymentInfo.save()\"]")));
	  }
	  
	  @Test(priority = 1)
	  public void addProdcutIntoCart() {
		  clickOnElement(driver.findElement(By.xpath("(//input[@value=\"Add to cart\"])[2]")));
		  System.out.println("Validate product added to cart"+isElementExist(driver.findElement(By.xpath("//p[contains(text(),'The product has been')]"))));
		  clickOnElement(driver.findElement(By.xpath("//li[@id=\"topcartlink\"]")));
		  System.out.println("Validate added product shown to cart"+isElementExist(driver.findElement(By.xpath("//a[@class=\"product-name\"]"))));
		  System.out.println("Validate product total price shown correctly"+isElementExist(driver.findElement(By.className("order-total"))));
		  clickOnElement(driver.findElement(By.xpath("//input[@id=\"termsofservice\"]")));
		  clickOnElement(driver.findElement(By.xpath("//button[@id=\"checkout\"]")));
	  }
	  
		/*
		 * @BeforeMethod public void loginIntoApp() {
		 * 
		 * }
		 * 
		 * @AfterMethod public void logoutFromApp() {
		 * 
		 * }
		 */

	  @BeforeTest
	  public void openBrowser() {
		  loadPropertyFile();
		  driver = setup("chrome", getValueFromPropertyFile("tricentisURL"));	
		  clickOnElement(driver.findElement(By.xpath("//a[@class=\"ico-login\"]")));
		  typeRequiredText(driver.findElement(By.xpath("//input[@id=\"Email\"]")), getValueFromPropertyFile("EmailID"));
		  typeRequiredText(driver.findElement(By.xpath("//input[@id=\"Password\"]")), getValueFromPropertyFile("Password"));
		  clickOnElement(driver.findElement(By.className("login-button")));
		  System.out.println("Validate login into webpage successfully: "+isElementExist(driver.findElement(By.xpath("//a[@class=\"account\"]"))));
		  setSleep(1000);
	  }

	  @AfterTest
	  public void closeBrowser() {
		  clickOnElement(driver.findElement(By.xpath("//a[@class=\"ico-logout\"]")));
		  System.out.println("Logout successfully");
		  driver.close();
	  }

}
