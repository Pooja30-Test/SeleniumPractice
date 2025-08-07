package browseropening;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

/*
-Open browser - Firefox
-Enter url as https://demo.automationtesting.in/Register.html
-validate
	* Title is Register or not and also print title character count
	* URL contains Register.html or not
- close the browser
*/

public class TestCase01 {

	public static void main(String[] args) {
    
		//Open browser - Firefox
		WebDriver driver=new FirefoxDriver();
		
		//Enter url as "https://demo.automationtesting.in/Register.html"
		driver.get("https://demo.automationtesting.in/Register.html");
		
		//Validate : Title is Register or not and also print title character count
		//           URL contains Register.html or not
		String expectedTitle = "Register";
		System.out.println("Title character count is: " +expectedTitle.length());
		
		String expectedURL = "Register.html";
		
		String actualTitle = driver.getTitle();
		String actualURL = driver.getCurrentUrl();
		
		System.out.println("Is title validation worked?" +actualTitle.equals(expectedTitle));
		System.out.println("Is URL validation worked?" +actualURL.contains(expectedURL));
		
		//close the browser
		driver.close();
	
	}

}
