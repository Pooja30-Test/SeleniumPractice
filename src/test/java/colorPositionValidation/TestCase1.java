package colorPositionValidation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/*
 * Open any browser
enter application url - https://demowebshop.tricentis.com/login
click on login button
validate
	- error message text
	- error message color
	- error message text font
	- error message is getting displayed above email input field
Validate
	checkbox is present before "Remember me?"
*/
public class TestCase1 {

	public static void main(String[] args) {
		//Open any browser
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		//enter application url - https://demowebshop.tricentis.com/login
		driver.get("https://demowebshop.tricentis.com/login");
		
		//click on login button
		driver.findElement(By.className("login-button")).click();
				
		
		WebElement errormsg = driver.findElement(By.cssSelector("div.message-error"));
		String actualText = errormsg.getText();
		
		System.out.println("Error msg: " +actualText);
		System.out.println("Error message color: " +errormsg.getCssValue("color"));
		System.out.println("Error message text font: " +errormsg.getCssValue("font-size"));
		System.out.println("Error message text family: " +errormsg.getCssValue("font-family"));
		
		//position validation
		Point errorLocation=errormsg.getLocation();
		int error_x=errorLocation.getX();
		int error_y=errorLocation.getY();
		System.out.println("Error msg x: "+error_x);
		System.out.println("Error msg y: "+error_y);
		Point emailLocation=driver.findElement(By.id("Email")).getLocation();
		int user_x=emailLocation.getX();
		int user_y=emailLocation.getY();
		System.out.println("Username x: "+user_x);
	    System.out.println("Username y: "+user_y);
					
		System.out.println("is error msg displayed above username input field? "+(error_y<user_y));
		
		//checkbox is present before "Remember me?"
		WebElement checkbox = driver.findElement(By.cssSelector("#RememberMe"));
		WebElement label = driver.findElement(By.cssSelector("label[for='Remember me']"));
		
		System.out.println("is present before Remember me?" +("checkbox.getLocation().getX()<label.getLocation().getY())"));
		
		if(checkbox.getLocation().getX()<label.getLocation().getY())
		{
			System.out.println("Checkbox is present before 'Remember me?'");
		}else
		{
			System.out.println("Checkbox is not present before 'Remember me?'");
		}
		
	}

}
