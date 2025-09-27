package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SearchEmployee 
{
	WebDriver ldriver;
	WebDriverWait lwait;
	JavascriptExecutor ljs;
	public SearchEmployee(WebDriver driver, WebDriverWait wait, JavascriptExecutor js)
	{
		ldriver=driver;
		lwait=wait;
		ljs=js;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//div[@class='oxd-autocomplete-text-input oxd-autocomplete-text-input--focus']//input[@placeholder='Type for hints...']")
	WebElement txtEnterName;
	
	@FindBy(xpath = "//span[normalize-space()='Ash J Tyson']")
	WebElement srchValueOftxtName;
	
	@FindBy(xpath = "//button[normalize-space()='Search']")
	WebElement btnSrch;
	
	public void setNameInSrchBox(String name)
	{
		lwait.until(ExpectedConditions.visibilityOf(txtEnterName));
		txtEnterName.sendKeys(name);
		lwait.until(ExpectedConditions.visibilityOf(srchValueOftxtName));
		srchValueOftxtName.click();
	}
	
	public void clickOnSrchBtn() 
	{
		lwait.until(ExpectedConditions.visibilityOf(btnSrch));
		btnSrch.click();
	}
	
	public boolean verifyNamePresentInGrid(String expectedName)
	{
		String foundname = ldriver.findElement(By.xpath("//div[@class='oxd-table-card']//div[@role='row']//div[@role='cell'][2]")).getText(); 
		if (foundname.equals(expectedName))
		{
			return true;
		}
		else
		{
			return false;
		}		
	}
	
}
