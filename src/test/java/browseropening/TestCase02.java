package browseropening;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

/* 
-Open browser - Edge
-Enter url as https://demo.vtiger.com/vtigercrm/index.php
-validate
	* Title is vtiger  or not and also print title character count
	* URL contains 'vtigercrm/index.php' or not
- close the browser
*/
public class TestCase02 {

	public static void main(String[] args) {
		
		//Open browser - Edge
		WebDriver driver=new EdgeDriver();
		
		//Enter url as "https://demo.vtiger.com/vtigercrm/index.php"
		driver.get("https://demo.vtiger.com/vtigercrm/index.php");

		//validate : Title is vtiger  or not and also print title character count
		//           URL contains 'vtigercrm/index.php' or not
		
		String expectedTitle = "vtiger";
		System.out.println("Title character count is : " +expectedTitle.length());
		
		String expectedURL = "vtigercrm/index.php";
		
		String actualTitle = driver.getTitle();
		String actualURL = driver.getCurrentUrl();
		
		System.out.println("Is title validation worked? " +actualTitle.equals(expectedTitle));
		System.out.println("Is URL validation worked? " +actualURL.contains(expectedURL));
		
		//close the browser
		driver.close();	
	}

}
