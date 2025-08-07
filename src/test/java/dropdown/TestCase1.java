package dropdown;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

/*
https://demo.automationtesting.in/Register.html
validate: year, month & date

* visible or not
* clickable or not
* multiselect allowed or not
* options count
* select option and validate new option is selected
* validate all option order	
* 		- year check ascending order
* 		- date check ascending order
* 		- month check sequence of months
*/
public class TestCase1 {

	public static void main(String[] args) {
		
		//open browser
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		//Open https://demo.automationtesting.in/Register.html
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://demo.automationtesting.in/Register.html");
		
		//validate: year, month & date
		
		
		WebElement dropdown = driver.findElement(By.id("yearbox"));
		WebElement dropdown1 = driver.findElement(By.cssSelector("select[ng-model=\"monthbox\"]"));
		WebElement dropdown2 = driver.findElement(By.cssSelector("select[ng-model=\"daybox\"]"));
		
		Select select = new Select(dropdown);
		Select select1 = new Select(dropdown1);
		Select select2 = new Select(dropdown2);

		
		//visible or not
		System.out.println("Is year dropdown visible? "+dropdown.isDisplayed());
		System.out.println("Is month dropdown visible? "+dropdown1.isDisplayed());
		System.out.println("Is day dropdown visible? "+dropdown2.isDisplayed());
		
		System.out.println("**************************************************************");
		//clickable or not
		System.out.println("Is year dropdown clickable or not? "+dropdown.isEnabled());
		System.out.println("Is month dropdown clickable or not? "+dropdown1.isEnabled());
		System.out.println("Is day dropdown clickable or not? "+dropdown2.isEnabled());
		
		System.out.println("**************************************************************");
		//multiselect allowed or not
		System.out.println("Is year dropdown multiselect or not? "+select.isMultiple());
		System.out.println("Is month dropdown multiselect or not? "+select1.isMultiple());
		System.out.println("Is day dropdown multiselect or not? "+select2.isMultiple());
		
		List<WebElement> options = select.getOptions();
		System.out.println("Year dropdown options count is: "+options.size());
		
		List<WebElement> options1 = select1.getOptions();
		System.out.println("Year dropdown options count is: "+options1.size());
		
		List<WebElement> options2 = select2.getOptions();
		System.out.println("Year dropdown options count is: "+options2.size());
		


		

	
	}

}
