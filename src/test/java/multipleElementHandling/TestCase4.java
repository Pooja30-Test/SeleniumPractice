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
Get mobile phone name count from phone finder
Print mobile phone name 
 */
public class TestCase4 {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://www.gsmarena.com/");
		
		String actualTitle = driver.getTitle();
		System.out.println("Is homepage title valid? "+actualTitle.contains("GSMArena.com"));
		
		String actualURL = driver.getCurrentUrl();
		System.out.println("Is homepage URL valid? " +actualURL.contains("gsmarena.com"));
		
		List<WebElement> obj = driver.findElements(By.cssSelector("div.brandmenu-v2 >ul>li>a"));
		System.out.println("Mobile phone name count from phone finder: "+obj.size());
		
		for(int i=0;i<obj.size();i++)
		{
			WebElement ele = obj.get(i);
			System.out.println("Mobile phones name from phone finder: "+ele.getText());
		}	
	}

}
