package switching;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import utilities.SeleniumUtil;

/*
 * Open browser and enter URL as https://jqueryui.com
click on sortable 
sort the element from 7 to 1
 */
public class Testcase2 extends SeleniumUtil {

	WebDriver driver;
	
	@Test
	public void sortElement()
	{
		clickOnElement(driver.findElement(By.linkText("Sortable")));
		WebElement frame = driver.findElement(By.cssSelector(".demo-frame"));
		driver.switchTo().frame(frame);
		Actions action = new Actions(driver);
		List<WebElement> items = driver.findElements(By.cssSelector("#sortable>li"));
		for(int i=items.size()-1;i>0;i--)
		{
			action.clickAndHold(items.get(i)).moveToElement(items.get(0)).build().perform();
			setSleep(1000);
		}
    }
	
	@BeforeTest
	public void openBrowser()
	{
		loadPropertyFile();
		driver = setup("Chrome", getValueFromPropertyFile("JQueryURL"));
	}
	
	@AfterTest
	public void closeBrowser()
	{
		driver.close();
	}
}
