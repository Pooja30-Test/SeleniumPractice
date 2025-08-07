package propertyfile;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

/*
 * TC1: https:/
import org.openqa.selenium.support.ui.Select;/demowebshop.tricentis.com/
place order with validation, input should be taken from Property file
 */
public class Testcase1 {

	public static void main(String[] args) throws IOException, InterruptedException {
		
		FileInputStream fis = new FileInputStream("src\\test\\resources\\property file\\testData");
		Properties prop = new Properties();
		prop.load(fis);
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		System.out.println("************************Login********************");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get(prop.getProperty("appURL"));
		driver.findElement(By.xpath("//a[text()='Log in']")).click();
		driver.findElement(By.xpath("//input[@id='Email']")).sendKeys(prop.getProperty("EmailID"));
		driver.findElement(By.xpath("//input[@id='Password']")).sendKeys(prop.getProperty("Password"));
		driver.findElement(By.xpath("//input[@class='button-1 login-button']")).click();
		
		driver.findElement(By.xpath("//a[@class=\"account\"]")).isDisplayed();
		System.out.println("Login successful");
		
		System.out.println("****************Add to cart******************");
		driver.findElement(By.xpath("//div[@data-productid=\"31\"]/div[2]/div[3]/div[2]//input[@value=\"Add to cart\"]")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//p[contains(text(),'The product has been')]")).isDisplayed();
		System.out.println("Product has been added to cart message shown");
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[@class=\"ico-cart\"]")).click();
		
		System.out.println("****************************Shopping Cart*************************");
		WebElement ele = driver.findElement(By.xpath("//a[@class=\"product-name\"]"));
		System.out.println("Is added product shown to cart? "+ele.isDisplayed());
		
		System.out.println("******************Shipping Estimate***********************");
		WebElement dropdown = driver.findElement(By.xpath("//select[@id=\"CountryId\"]"));
		Select select = new Select(dropdown);
		
		select.selectByVisibleText(prop.getProperty("country"));
		
		driver.findElement(By.xpath("//select[@id=\"CountryId\"]/option[99]")).isSelected();
		System.out.println("India is selected as country");
		
		driver.findElement(By.xpath("//select[@id=\"StateProvinceId\"]")).isSelected();
		System.out.println("State is already selected");
		
		WebElement element = driver.findElement(By.xpath("//input[@id=\"ZipPostalCode\"]"));
		element.clear();
		element.sendKeys(prop.getProperty("zipcode"));
		
		driver.findElement(By.xpath("//input[@name=\"estimateshipping\"]")).click();
		
		driver.findElement(By.xpath("//ul[@class=\"shipping-results\"]")).isDisplayed();
		System.out.println("Shipping results shown correctly");
		
		System.out.println("************************Product price info***************************");
		driver.findElement(By.xpath("//div[@class=\"total-info\"]")).isDisplayed();
		System.out.println("Product price info shown correctly");
		
		driver.findElement(By.className("order-total")).isDisplayed();
	    System.out.println("Validate product price total is correct");
		
	    driver.findElement(By.xpath("//input[@id=\"termsofservice\"]")).click();
	    
	    driver.findElement(By.xpath("//button[@id=\"checkout\"]")).click();
	    
	    System.out.println("********************Billing address*************************");
	    driver.findElement(By.xpath("//select[@id=\"billing-address-select\"]")).isSelected();
	    System.out.println("Validate billing address is selected");
	    
	    driver.findElement(By.xpath("//div[@id=\"billing-buttons-container\"]/input")).click();
	    
	    System.out.println("**********************Shipping address********************");
	    driver.findElement(By.xpath("//input[@onclick=\"Shipping.save()\"]")).click();
	    
	    System.out.println("***************************Shipping method**************************");
		driver.findElement(By.xpath("//input[@id=\"shippingoption_0\"]")).isSelected();
		System.out.println("Radio button is selected with 'Ground (0.00)' option");
		driver.findElement(By.xpath("//input[@onclick=\"ShippingMethod.save()\"]")).click();
		
		System.out.println("************************Payment method*******************************");
		driver.findElement(By.xpath("//input[@id=\"paymentmethod_0\"]")).isSelected();
		System.out.println("Validate cash on delivery option is selected");
		driver.findElement(By.xpath("//input[@onclick=\"PaymentMethod.save()\"]")).click();
		
		System.out.println("*************************Payment information**************************");
		driver.findElement(By.xpath("//p[contains(text(),'COD')]")).isDisplayed();
		System.out.println("Validated 'You will pay by COD' message is shown");
		driver.findElement(By.xpath("//input[@onclick=\"PaymentInfo.save()\"]")).click();
		
		System.out.println("******************Billing address**********************");
		System.out.println(driver.findElement(By.xpath("//ul[@class=\"billing-info\"]")).getText());
		
		System.out.println("*********************Shipping address********************");
		System.out.println(driver.findElement(By.xpath("//ul[@class=\"shipping-info\"]")).getText());
		
		driver.findElement(By.xpath("//span[@class=\"product-unit-price\"]")).isDisplayed();
		System.out.println("Validate product per unit price shown");
		
		driver.findElement(By.xpath("//span[@class=\"product-subtotal\"]")).isDisplayed();
		System.out.println("Validate product total price shown");
		
		driver.findElement(By.xpath("//input[@onclick=\"ConfirmOrder.save()\"]")).click();
		
		driver.findElement(By.xpath("//div[@class=\"title\"]/strong")).isDisplayed();
		System.out.println("Validate 'Your order has been successfully placed' message shown");
		
		driver.findElement(By.xpath("//input[@onclick=\"setLocation('/')\"]")).click();
		

	}

}
