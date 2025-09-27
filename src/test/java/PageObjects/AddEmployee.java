package PageObjects;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import junit.framework.Assert;
import utilities.CalenderUtils;

public class AddEmployee 
{
	WebDriver ldriver;
	WebDriverWait lwait;
	JavascriptExecutor ljs;
	CalenderUtils calender;
	public AddEmployee(WebDriver driver, WebDriverWait wait, JavascriptExecutor js)
	{
		ldriver=driver;
		lwait=wait;
		ljs=js;
		calender = new CalenderUtils();
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name'][normalize-space()='PIM']")
	WebElement linkPIM_menu;
	
	@FindBy(xpath = "//button[normalize-space()='Add']")
	WebElement btnAdd;
	
	@FindBy(xpath = "//i[@class='oxd-icon bi-plus']")
	WebElement linkUploadImg;
	
	@FindBy(xpath = "//input[@placeholder='First Name']")
	WebElement txtFirstName;
	
	@FindBy(xpath = "//input[@placeholder='Middle Name']")
	WebElement txtMiddleName;
	
	@FindBy(xpath = "//input[@placeholder='Last Name']")
	WebElement txtLastName;
	
	@FindBy(xpath = "//button[normalize-space()='Save']")
	WebElement btnBasicInfoSave;
	
	@FindBy(xpath = "//label[text()='Other Id']//parent::div//following::div[1]//input[@class='oxd-input oxd-input--active']")
	WebElement txtOtherID;
	
	@FindBy(xpath = "//label[contains(text(), 'License Number')]//parent::div//following::div[1]//input[@class='oxd-input oxd-input--active']")
	WebElement txtDriverLicenseNo;
	
	@FindBy(xpath = "//label[text()='License Expiry Date']//parent::div//following::div[1]//i")
	WebElement calenderLicenseExp;
	
	@FindBy(xpath = "//label[normalize-space()='Nationality']//following::div[1]//i")
	WebElement dropdownNationality;
			
	@FindBy(xpath = "//label[normalize-space()='Marital Status']//following::div[1]//i")
	WebElement dropdownMarital;
	
	@FindBy(xpath = "//label[normalize-space()='Date of Birth']//following::div[1]//i")
	WebElement calenderDateOfBirth;
	
	@FindBy(xpath = "//label[normalize-space()='Female']")
	WebElement rdoFemale;
	
	@FindBy(xpath = "//label[normalize-space()='Male']")
	WebElement rdoMale;
	
	@FindBy(xpath = "//div[@class='orangehrm-horizontal-padding orangehrm-vertical-padding']//button[@type='submit'][normalize-space()='Save']")
	WebElement btnDetailPageSave;
	
	@FindBy(xpath = "//div[@class='oxd-toast oxd-toast--success oxd-toast-container--toast']")
	WebElement msgSucess;
		
	public void clickOnPimMenu()
	{
		lwait.until(ExpectedConditions.visibilityOf(linkPIM_menu));
		linkPIM_menu.click();
	}
	
	public void clickOnAddbtn()
	{
		lwait.until(ExpectedConditions.visibilityOf(btnAdd));
		btnAdd.click();
	}
	
	public void uploadUserProfileImg() throws AWTException 
	{
		Robot robot = new Robot();
		StringSelection ss = new StringSelection(".//uploads//Screenshot 2025-05-31 111151.png");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss, null);
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
	}
	
	public void setFirstName(String name)
	{
		lwait.until(ExpectedConditions.visibilityOf(txtFirstName));
		txtFirstName.sendKeys(name);
	}
	
	public void setMiddleName(String middleName)
	{
		lwait.until(ExpectedConditions.visibilityOf(txtMiddleName));
		txtMiddleName.sendKeys(middleName);
	}
	
	public void setLastName(String lastName)
	{
		lwait.until(ExpectedConditions.visibilityOf(txtLastName));
		txtLastName.sendKeys(lastName);
	}
	
	public void clckOnBasicInfoSaveBtn() 
	{
		lwait.until(ExpectedConditions.visibilityOf(btnBasicInfoSave));
		btnBasicInfoSave.click();
	}
	
	public void validatePersonalViewPageRedirection(String partialUrl) throws InterruptedException 
	{
		Thread.sleep(2000);
		ljs.executeScript("return document.readyState").equals("complete");
		Assert.assertTrue(ldriver.getCurrentUrl().contains(partialUrl));
	}
	
	public void setOtherID(String otherId) 
	{
		ljs.executeScript("window.scrollBy(0,500)");
		lwait.until(ExpectedConditions.visibilityOf(txtOtherID));
		txtOtherID.sendKeys(otherId);
	}
	
	public void setLicenseNo(String licenseNo)
	{
		lwait.until(ExpectedConditions.visibilityOf(txtDriverLicenseNo));
		txtDriverLicenseNo.sendKeys(licenseNo);
	}
	
	public void setLicenseExpDate(String licenseExpDate) throws Exception
	{
		calenderLicenseExp.click();
		calender.selectDate(ldriver, licenseExpDate, "dd/MMM/yyyy");		
	}
	
	public void selectNationality(String nationality)
	{
		lwait.until(ExpectedConditions.visibilityOf(dropdownNationality));
		dropdownNationality.click();
		List<WebElement> listOfNationality=lwait.until
				(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//div[@role='option']//span")));
		for (WebElement nationality1 : listOfNationality)
		{
			if (nationality1.getText().equals(nationality)) 
			{
				nationality1.click();
				break;
			}
		}
	}
	
	public void selectMaratialStatus(String status)
	{
		ljs.executeScript("window.scrollBy(0,200)");
		lwait.until(ExpectedConditions.visibilityOf(dropdownMarital));
		dropdownMarital.click();
		List<WebElement> liststatus=lwait.until
				(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//div[@role='option']//span")));
		for (WebElement s : liststatus) 
		{
			if (s.getText().equals(status))
			{
				s.click();
				break;
			}
		}
	}
	
	public void selectBirthDate(String birthDate) throws Exception
	{
		calenderDateOfBirth.click();
		Thread.sleep(3000);
		calender.selectDate(ldriver, birthDate, "dd/MMM/yyyy");	
	}
	
	public void selctGender()
	{
		lwait.until(ExpectedConditions.visibilityOf(rdoFemale));
		rdoFemale.click();
	}
	
	public void clickOnDetailPgeSaveBtn()
	{
		lwait.until(ExpectedConditions.visibilityOf(btnDetailPageSave));
		btnDetailPageSave.click();
	}
	
	public boolean verifySaveSuccessfulMsg() 
	{
		lwait.until(ExpectedConditions.visibilityOf(msgSucess));
		if(msgSucess.isDisplayed())
		{
			return true;
		}
		return false;
	}
}
	
	
	
	

