package utilities;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import PageObjects.AddEmployee;
import PageObjects.LoginPage;
import PageObjects.SearchEmployee;

public class Init 
{
	public static WebDriver driver;
	public static WebDriverWait wait;
	public static JavascriptExecutor js;
	public static LoginPage login;
	public static AddEmployee emp;
	public static SearchEmployee srch;
	public static void initVariables()
	{
		driver = new ChromeDriver();
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		js = (JavascriptExecutor) driver;
	}
}
