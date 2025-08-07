package webpages_orangeHRM;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.SeleniumUtil;

public class PersonalDetailsPage extends SeleniumUtil {

	public PersonalDetailsPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}	
	//Job Link
	@FindBy(xpath="//a[text()='Job']")
	private WebElement jobTab;
	
	//Job Title Dropdown
	@FindBy(xpath="//div[div[label[text()=\"Job Title\"]]]/div[2]")
	private WebElement jobTitleDropdown;
	
	//Job Title Dropdown Elements
	@FindBy(xpath="//div[@role=\"listbox\"]")
	private List <WebElement> jobDropdownElements;
	
	//Save Button
	@FindBy(xpath="//button[@type=\"submit\"]")
	private WebElement saveButton;
	
	//Function: Update PIM
	public void updatePIM()
	{
		waitForElementToBePresent(jobTab);
		clickOnElement(jobTab);
		clickOnElement(jobTitleDropdown);
		for(WebElement jobTitle : jobDropdownElements )
		{
			jobDropdownElements.get(0);
			System.out.println(jobTitle.getText());
		}
		
		jobDropdownElements.getLast();
		clickOnElement(saveButton);		
	}
}