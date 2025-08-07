package mouseoverpractice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

/*
Perform mouse hover in 
	1.flipkart
	2.https://www.espncricinfo.com/
 */
public class TestCase1 {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://www.flipkart.com/");
		
		driver.findElement(By.xpath("//span[text()='TVs & Appliances']")).click();
		
		Actions act = new Actions(driver);
		
		List<WebElement> menuList = driver.findElements(By.xpath("//div[@class=\"bpjkJb\"]/span"));
		
		for(int i=0;i<menuList.size();i++)
		{
			act.moveToElement(menuList.get(i)).perform();
			Thread.sleep(1000);
		}
				
	}

}
