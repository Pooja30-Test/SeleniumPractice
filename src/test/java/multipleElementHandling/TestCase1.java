package multipleElementHandling;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

/*
 * https://demo.automationtesting.in/Register.html
print all menu count and names
 */
public class TestCase1 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://demo.automationtesting.in/Register.html");
		
		 List<WebElement> obj = driver.findElements(By.cssSelector("div>div>ul>li>a"));
		 
		 System.out.println("Menu count: "+obj.size());
		
		 for(int i=0;i<obj.size();i++)
		 {
			 WebElement element = obj.get(i);
			 System.out.println("Menu name:" +element.getText());
		 }
	}

}
