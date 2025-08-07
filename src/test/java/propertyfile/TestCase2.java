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
 * TC2:https://demo.vtiger.com/vtigercrm/index.php?module=Leads&view=List&app=MARKETING
create lead validate it
update lead validate it
delete lead validate it

date should come from property file
 */
public class TestCase2 {

	public static void main(String[] args) throws IOException, InterruptedException {
		
		FileInputStream fis = new FileInputStream("src\\test\\resources\\property file\\testData2");
		Properties prop = new Properties();
		prop.load(fis);
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get(prop.getProperty("appURL"));
		
		//create lead validate it
		driver.findElement(By.xpath("//button[@class=\"button buttonBlue\"]")).click();
		String actualTitle=driver.getTitle();
		System.out.println("Is login successful? "+actualTitle.equals("Dashboard"));
		
		driver.findElement(By.xpath("//div[@class=\"row app-navigator\"]")).click();
		
		driver.findElement(By.xpath("//div[@id=\"MARKETING_modules_dropdownMenu\"]")).click();
		
		driver.findElement(By.xpath("//a[@title=\"Leads\"]")).click();
		String actualTitle1=driver.getTitle();
		System.out.println("Is navigated to Leads page? "+actualTitle1.equals("Leads"));
		
		System.out.println("*******************Create and Validate Leads record***********************");
		driver.findElement(By.xpath("//button[@id=\"Leads_listView_basicAction_LBL_ADD_RECORD\"]")).click();
		
		WebElement dropdown = driver.findElement(By.xpath("//select[@name=\"salutationtype\"]"));
		Select select = new Select(dropdown);
		select.selectByValue("Ms.");
		
		driver.findElement(By.xpath("//input[@name=\"firstname\"]")).sendKeys(prop.getProperty("FirstName"));
		
		driver.findElement(By.xpath("//input[@name=\"lastname\"]")).sendKeys(prop.getProperty("LastName"));
		
		driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
		
		driver.findElement(By.xpath("//a[@title=\"Leads\"]/h4")).click();
		
		driver.findElement(By.xpath("//input[@name=\"firstname\"]")).sendKeys(prop.getProperty("FirstName"));
		
		driver.findElement(By.xpath("//div[@class=\"table-actions\"]/button")).click();
		
		System.out.println("Is created leads record shown? "+driver.findElement(By.xpath("//td[@title=\"Pooja\"]")).isDisplayed());
		
		//update lead validate it
		Thread.sleep(1000);
	    driver.findElement(By.xpath("//input[@type=\"checkbox\" and contains(@class,\"listViewEntriesCheckBox\")]")).click();
		driver.findElement(By.id("Leads_listView_massAction_LBL_EDIT")).click();
		driver.findElement(By.id("Leads_editView_fieldName_company")).sendKeys(prop.getProperty("Company"));
		driver.findElement(By.id("Leads_editView_fieldName_designation")).sendKeys(prop.getProperty("Designation"));
		driver.findElement(By.className("saveButton")).click();
		System.out.println("Is updated leads record shown? "+driver.findElement(By.xpath("//td[@data-name=\"company\"]")).isDisplayed());
		
		//delete lead validate it
		Thread.sleep(1000);
	    driver.findElement(By.cssSelector("input.listViewEntriesCheckBox")).click();
	    driver.findElement(By.id("Leads_listView_massAction_LBL_DELETE")).click();
	    driver.findElement(By.xpath("//button[text()=\"Yes\"]")).click();
		System.out.println("Is deleted leads record shown? "+driver.findElement(By.xpath("//td[@data-name=\"company\"]")).isDisplayed());
		
	}

}
