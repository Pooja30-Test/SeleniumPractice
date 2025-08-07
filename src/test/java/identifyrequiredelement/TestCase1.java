package identifyrequiredelement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/*
 * - open browser
	- enter application url https://demowebshop.tricentis.com/
	- click on login link
	- enter username as tester01@vomoto.com
	- enter password as Abc@12345
	- click on login button
	- validate homepage is opened with Title
	- click on logout link
	
	email: tester01@vomoto.com
	password: Abc@12345
 */
public class TestCase1 {

	public static void main(String[] args) {
		//open browser
		WebDriver driver = new ChromeDriver();
		
		//enter application url https://demowebshop.tricentis.com/
		driver.get("https://demowebshop.tricentis.com/");
		
		//click on login link
		driver.findElement(By.className("ico-login")).click();
		
		//enter username as tester01@vomoto.com
		driver.findElement(By.id("Email")).sendKeys("tester01@vomoto.com");
		
		//enter password as Abc@12345
		driver.findElement(By.id("Password")).sendKeys("Abc@12345");
		
		//click on login button
		driver.findElement(By.className("login-button")).click();
		
		//validate homepage is opened with Title
		String actualTitle = driver.getTitle();
		System.out.println("Is homepage open with title? " +actualTitle.equals("Demo Web Shop"));
		
		//click on logout link
		driver.findElement(By.className("ico-logout")).click();
		
	}

}
