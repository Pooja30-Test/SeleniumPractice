package multipleElementHandling;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

/*
open https://www.google.com/
type selenium
print suggestion count and suggestions
 */
public class TestCase3 {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.google.com/");
		
		driver.findElement(By.cssSelector("#APjFqb")).sendKeys("Selenium");
		
		List<WebElement> object = driver.findElements(By.cssSelector("ul>li.sbct"));
		System.out.println("Print suggestion count: " +object.size());
		
		for(int i=0;i<object.size();i++)
		{
			WebElement ele = object.get(i);
			System.out.println("Print suggestions: "+ele.getText());
		}
		
	}

}
