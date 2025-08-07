package mouseoverpractice;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

/*
 * Perform mouse hover in
	https://www.espncricinfo.com/

 */
public class Testcase3 {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://www.espncricinfo.com/");
		TakesScreenshot shot = (TakesScreenshot)driver;
		File screenshot = shot.getScreenshotAs(OutputType.FILE);
		
		Actions act = new Actions(driver);
		
		List<WebElement> ele = driver.findElements(By.cssSelector(".ds-popper-wrapper>a"));
		for(int i=0;i<ele.size();i++)
		{
			act.moveToElement(ele.get(i)).perform();
			Thread.sleep(1000);
			try {
				FileUtils.copyFile(screenshot, new File("src\\test\\resources\\Screenshots\\scr1.jpg"));
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		}
		
		
	}

}