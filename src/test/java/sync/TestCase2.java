package sync;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

/*
 *  open browser
	- enter application url https://www.saucedemo.com/
	- enter username as standard_user
	- enter password as secret_sauce
	- click on login button
	- validate homepage with URL
	- logout from the application
 */
public class TestCase2 {

	public static void main(String[] args) {
		// open browser
		WebDriver driver = new ChromeDriver();
		
		//enter application url https://www.saucedemo.com/
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		
		//enter username as standard_user
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		
		//enter password as secret_sauce
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		
		//click on login button
		driver.findElement(By.id("login-button")).click();
		
		//validate homepage with URL
		String actualURL = driver.getCurrentUrl();
		System.out.println("Validate Homepage URL is correct? " +actualURL.contains("inventory.html"));
		
		//logout from the application
		driver.findElement(By.id("react-burger-menu-btn")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("logout_sidebar_link")));
		driver.findElement(By.id("logout_sidebar_link")).click();

	}

}
