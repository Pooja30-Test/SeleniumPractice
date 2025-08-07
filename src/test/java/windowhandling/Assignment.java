package windowhandling;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import utilities.SeleniumUtil;

/*
 * 	https://erail.in/
	click on eCatering
	any station (Itarsi)
	enter train number 12627
	click submit
	print all restaurant names
	go back home page
	perform following
	1. from: Pune
	2. to: Bangalore
	3. date from next month
	4. click on get trains
	print all the train numbers and name which are running on that particular date
 */
public class Assignment extends SeleniumUtil {
	
	WebDriver driver;
	
	@Test (priority = 1)
	public void orderFood()
	{
		
		clickOnElement(driver.findElement(By.linkText("eCatering")));
		for(String handle : driver.getWindowHandles())
		{
			driver.switchTo().window(handle);
		}
		clickOnElement(driver.findElement(By.xpath("(//div[starts-with(@class,\"absolute flex h-full\")])[1]")));
		typeRequiredText(driver.findElement(By.cssSelector(".form-input.pl-12.text-sm")),"Itarsi jn");
		clickOnElement(driver.findElement(By.xpath("//div[contains(@class,\"items-start\")]//p[text()=\"ITARSI\"]")));
		List<WebElement> resturantList = driver.findElements(By.xpath("//div[@class=\"flex flex-wrap items-center mb-2 undefined\"]//following::h5"));

		System.out.println("Items count: " +resturantList.size());
		for(int i=0;i<resturantList.size();i++)
		{
			WebElement object = resturantList.get(i);
			System.out.println("Items names: " + object.getText());
		}	
		
		driver.close();
		}
	
	@Test(priority = 2)
	public void getTrainInfo()
	{
		typeRequiredText(driver.findElement(By.id("txtStationFrom")), getValueFromPropertyFile("sourceStation"));
		clickOnElement(driver.findElement(By.xpath("//div[@title=\"Pune Jn\"]")));
		typeRequiredText(driver.findElement(By.id("txtStationTo")), getValueFromPropertyFile("destinationStation"));		clickOnElement(driver.findElement(By.xpath("//div[@title=\"Pune Jn\"]")));
		clickOnElement(driver.findElement(By.xpath("//div[@title=\"Bangalore East\"]")));
		clickOnElement(driver.findElement(By.id("tdDateFromTo")));
		clickOnElement(driver.findElement(By.xpath("//td[@onclick=\"DoDateSelect(1757356200000)\"]")));
		clickOnElement(driver.findElement(By.id("tdTrainFromTo")));
		List<WebElement> trainRows = driver.findElements(By.xpath("//div[@id=\"divTrainsList\"]/table/tbody/tr"));
		for(WebElement row : trainRows)
		{
			List<WebElement> cells = row.findElements(By.tagName("td"));
			if(cells.size()>=2)
			{
				String trainNumber = cells.get(0).getText().trim();
				String trainName = cells.get(1).getText().trim();
				
				System.out.println("Train number: "+trainNumber+ "\tTrain name: "+trainName);
			}
		}
	}
	
	@BeforeTest
	public void openBrowser()
	{
		loadPropertyFile();
		driver = setup("chrome", getValueFromPropertyFile("appURL2"));
	}
	
	@AfterTest
	public void closeBrowser()
	{
		driver.quit();
	}
	

}
