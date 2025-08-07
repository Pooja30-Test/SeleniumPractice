package identifyrequiredelement;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/*
 * 
	- open browser
	- enter application url https://opensource-demo.orangehrmlive.com/web/index.php/auth/logi
	- enter username as Admin
	- enter password as admin123
	- click on login button
	- validate homepage with URL
 */
public class TestCase2 {
	
	public static void main(String[] args) {
		//open browser
		WebDriver driver = new ChromeDriver();
		
		//enter application url https://opensource-demo.orangehrmlive.com/
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://opensource-demo.orangehrmlive.com/");
		
		//enter username as Admin
		driver.findElement(By.name("username")).sendKeys("Admin");
		
		//enter password as admin123
		driver.findElement(By.name("password")).sendKeys("admin123");
		
		//click on login button
		driver.findElement(By.className("orangehrm-login-button")).click();
		
		//validate homepage with URL
		String actualURL = driver.getCurrentUrl();
		System.out.println("Is login successful? " +actualURL.contains("index.php"));	
		
	}
}
