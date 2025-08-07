package multipleElementHandling;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

/*
 * https://demowebshop.tricentis.com/
login and get product count and names
 */
public class TestCase2 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demowebshop.tricentis.com/");
		
		driver.findElement(By.cssSelector(".ico-login")).click();
		driver.findElement(By.cssSelector("#Email")).sendKeys("tester01@vomoto.com");
		driver.findElement(By.cssSelector("#Password")).sendKeys("Abc@12345");
		driver.findElement(By.cssSelector(".login-button")).click();
		
		List<WebElement> obj = driver.findElements(By.cssSelector("div>div>div>div>h2>a"));
		System.out.println("Product count: " +obj.size());
		
		for(int i=0;i<obj.size();i++)
		{
			WebElement ele = obj.get(i);
			System.out.println("Product name: " +ele.getText());
		}
		
		
	}

}
