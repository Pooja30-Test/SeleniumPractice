package mouseoverpractice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/*
 * login into application by fetching username and password from application 
	https://opensource-demo.orangehrmlive.com/web/index.php/auth/login
 */
public class TestCase2 {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		List<WebElement> credentials = driver.findElements(By.cssSelector(".orangehrm-demo-credentials>p"));
		String userName = credentials.get(0).getText().replace("Username : ", "");
		String password = credentials.get(1).getText().replace("Password : ", "");
		
		System.out.println("Fetched credentials:\n" +userName+ "\n" +password);
					
		driver.findElement(By.name("username")).sendKeys(userName, Keys.chord(Keys.CONTROL,"a"),
																						Keys.chord(Keys.CONTROL,"c"),
																						Keys.chord(Keys.CONTROL,"v"));
										
		driver.findElement(By.name("password")).sendKeys(password, Keys.chord(Keys.CONTROL,"a"),
																	Keys.chord(Keys.CONTROL,"c"),
																	Keys.chord(Keys.CONTROL,"v"));

		driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
	}

}
