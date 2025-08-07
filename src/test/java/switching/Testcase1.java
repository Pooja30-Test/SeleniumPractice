package switching;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import utilities.SeleniumUtil;

/*
 * https://the-internet.herokuapp.com/javascript_alerts
Handle all JAVA Script popups
 */
public class Testcase1 extends SeleniumUtil {
		WebDriver driver;
		
		@Test
		public void handleJSAlertPopup()
		{
			clickOnElement(driver.findElement(By.xpath("//button[@onclick=\"jsAlert()\"]")));
			System.out.println("Alert message: "+driver.switchTo().alert().getText());
			driver.switchTo().alert().accept();
		}
		
		@Test
		public void handleJSConfirmPopup() 
		{
			clickOnElement(driver.findElement(By.xpath("//button[@onclick=\"jsConfirm()\"]")));
			System.out.println("Alert message: "+driver.switchTo().alert().getText());
			driver.switchTo().alert().accept();
		}
		
		@Test
		public void handleJSPromptPopup() 
		{
			clickOnElement(driver.findElement(By.xpath("//button[@onclick=\"jsPrompt()\"]")));
			System.out.println("Alert message: "+driver.switchTo().alert().getText());
			driver.switchTo().alert().sendKeys("Pooja");
			driver.switchTo().alert().accept();
			System.out.println(getTextFromElement(driver.findElement(By.xpath("//p[@id=\"result\"]"))));
		}
		
		@BeforeTest
		public void openBrowser()
		{
			loadPropertyFile();
			driver=setup("chrome", getValueFromPropertyFile("JavaScriptAlertURL"));
		}
	
		@AfterTest
		public void closeBrowser() 
		{
			  driver.close();
		}


}
