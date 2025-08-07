package browseropening;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/*-Open browser - Chrome
-Enter url as https://www.flipkart.com/
-print the Title and also print title character count
- close the browser
*/

public class TestCase03 {

	public static void main(String[] args) {
		
		//Open browser - Chrome
		WebDriver driver=new ChromeDriver();
		
        //Enter url as "https://www.flipkart.com/"
		driver.get("https://www.flipkart.com/");
		
		//print the Title and also print title character count
		System.out.println("Title of flipkart webpage is: " +driver.getTitle());
		System.out.println("Character count of title is: " +driver.getTitle().length());
		
		//close the browser
		driver.close();		
	}

}
