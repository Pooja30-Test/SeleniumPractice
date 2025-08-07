package sync;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/*
 * - open browser
	- enter application url https://opensource-demo.orangehrmlive.com/web/index.php/auth/logi
	- enter username as Admin
	- enter password as admin123
	- click on login button
	- validate homepage with URL
	- logout from the application
 */
public class TestCase1 {

	public static void main(String[] args) {
		//open browser
		WebDriver driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		//enter application url https://opensource-demo.orangehrmlive.com/web/index.php/auth/logi
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/logi");
		
		//enter username as Admin
		driver.findElement(By.name("username")).sendKeys("Admin");
		
		//enter password as admin123
		driver.findElement(By.name("password")).sendKeys("admin123");
		
		//click on login button
		driver.findElement(By.className("orangehrm-login-button")).click();
		
		//validate homepage with URL
		String actualURL = driver.getCurrentUrl();
		System.out.println("Validate Homepage URL is correct? " +actualURL.contains("dashboard"));
		
		//logout from the application

		

	}

}
