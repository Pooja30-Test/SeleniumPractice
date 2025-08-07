package multipleElementHandling;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

/*
Open gsmarena.com
Validate home page
Click on Samsung phone link present in phone finder
Get device count and print on console
Print all the device names on the console
 */
public class TestCase5 {

	public static void main(String[] args) {
		
		//Open Chrome browser
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		//Open gsmarena.com
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://www.gsmarena.com/");
		
		//Validate home page
		String actualTitle = driver.getTitle();
		System.out.println("Is homepage title valid? "+actualTitle.contains("GSMArena.com"));
		
		String actualURL = driver.getCurrentUrl();
		System.out.println("Is homepage URL valid? " +actualURL.contains("gsmarena.com"));
		
		//Click on Samsung phone link present in phone finder
		driver.findElement(By.cssSelector("div.brandmenu-v2>ul>li>a[href=\"samsung-phones-9.php\"]")).click();
		
		//Get device count and print on console
		List<WebElement> obj = driver.findElements(By.cssSelector("div.makers>ul>li>a"));
		System.out.println("Samsung device count is: "+obj.size());

		//Print all the device names on the console
		for(int i=0;i<obj.size();i++)
		{
			WebElement ele = obj.get(i);
			System.out.println("All present Samsung devices name: "+ele.getText());
		}
		
	}

}
