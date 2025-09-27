package PageObjects;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.junit.Assert;

public class LoginPage 
{
	public WebDriver ldriver;
	public WebDriverWait lwait;
	public JavascriptExecutor ljs;
	public LoginPage(WebDriver driver, WebDriverWait wait, JavascriptExecutor js)
	{	
		ldriver=driver;
		lwait=wait;
		ljs=js;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = "[name='username']")
	WebElement txtUsername;
	
	@FindBy(css = "[name='password']")
	WebElement txtPassword;
	
	@FindBy(xpath = "//button[normalize-space()='Login']")
	WebElement btnLogin;
	
	@FindBy(xpath = "//p[@class='oxd-userdropdown-name']")
	WebElement linkProfile;
	
	@FindBy(xpath = "//a[normalize-space()='Logout']")
	WebElement linkLogout;
	
	public void setUsername(String usrname) 
	{
		lwait.until(ExpectedConditions.visibilityOf(txtUsername));
		txtUsername.sendKeys(usrname);
	}
	public void setUserpassword(String password)
	{
		lwait.until(ExpectedConditions.visibilityOf(txtPassword));
		txtPassword.sendKeys(password);
	}
	public void clickOnLogin()
	{
		lwait.until(ExpectedConditions.visibilityOf(btnLogin));
		btnLogin.click();
	}
	public void verifyPageTitle(String title)
	{
		ljs.executeScript("return document.readyState").equals("complete");
		Assert.assertEquals(title, ldriver.getTitle());		
	}
	public void clickOnProfile() 
	{
		lwait.until(ExpectedConditions.visibilityOf(linkProfile));
		linkProfile.click();
	}
	public void clickOnLogot() 
	{
		lwait.until(ExpectedConditions.visibilityOf(linkLogout));
		linkLogout.click();
	}
}
