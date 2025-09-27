package stepDefinations;

import java.awt.AWTException;

import PageObjects.AddEmployee;
import PageObjects.LoginPage;
import PageObjects.SearchEmployee;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;
import utilities.Init;

public class Steps extends Init
{
	
	//Steps for Login scenario
	@Given("Launch chrome browser")
	public void launch_chrome_browser() 
	{
		Init.initVariables();
		login = new LoginPage(driver, wait, js);
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}
	@When("User enter {string} as username and {string} as password")
	public void user_enter_as_username_and_as_password(String userName, String Password) 
	{
		login.setUsername(userName);
		login.setUserpassword(Password);
	}
	@When("Click on login button")
	public void click_on_login_button() 
	{
		login.clickOnLogin();
	}
	@Then("Page title should be {string}")
	public void page_title_should_be(String title) 
	{
		login.verifyPageTitle(title);
	}
	
	// Steps for Logout scenario
	@Given("Click on user profile dropdown")
	public void click_on_user_profile_dropdown() 
	{
		login.clickOnProfile();
	}
	@When("User click on logout link")
	public void user_click_on_logout_link() 
	{
		login.clickOnLogot();
	}
	@Then("User should get redirect to {string} url")
	public void user_should_get_redirect_to_url(String currentUrl) 
	{
		if(driver.getCurrentUrl().equals(currentUrl))
		{
			System.out.println("Sucessfully resirectd to "+currentUrl);
		}
		else
		{
			System.out.println("Failed case...closing browser");
			driver.quit();
		}
	}
	@Then("Close the browser")
	public void close_the_browser() 
	{
		driver.quit();
	}

// Add new Employee methods
	@When("User click on PIM left menu")
	public void user_click_on_pim_left_menu() 
	{
	    emp = new AddEmployee(driver, wait, js);
	    emp.clickOnPimMenu();
	}
	
	@Then("click on add employee button")
	public void click_on_add_employee_button() 
	{
		emp.clickOnAddbtn();
	}

	
	@Then("User upload profile image")
	public void user_upload_profile_image() throws AWTException 
	{
		emp.uploadUserProfileImg();
	}
	@Then("User enter first name as {string}")
	public void user_enter_first_name_as(String firstName) 
	{
		emp.setFirstName(firstName);
	}
	@Then("User enter middle name as {string}")
	public void user_enter_middle_name_as(String middleName) 
	{
		emp.setMiddleName(middleName);
	}
	@Then("user enter last name as {string}")
	public void user_enter_last_name_as(String lastName) 
	{
		emp.setLastName(lastName);
	}
	@Then("Click on basic info save button")
	public void click_on_basic_info_save_button() throws InterruptedException 
	{
		emp.clckOnBasicInfoSaveBtn();
		Thread.sleep(5000);
	}
	@Then("User should redirect to {string} link")
	public void user_should_redirect_to_link(String partailUrl) throws InterruptedException 
	{
		emp.validatePersonalViewPageRedirection(partailUrl);
	}
	@Then("User enter other id as {string}")
	public void user_enter_other_id_as(String otherId) 
	{
		emp.setOtherID(otherId);
	}
	@Then("User enter driving License number as {string}")
	public void user_enter_driving_license_number_as(String licenceNo) 
	{
		emp.setLicenseNo(licenceNo);
	}
	@Then("User enter driving license date as {string}")
	public void user_enter_driving_license_date_as(String licenceDate) throws Exception 
	{
		emp.setLicenseExpDate(licenceDate);
	}
	@Then("User select nationality as {string}")
	public void user_select_nationality_as(String nationality)
	{
		emp.selectNationality(nationality);
	}
	@Then("USer select marital status as {string}")
	public void u_ser_select_marital_status_as(String mStatus) 
	{
		emp.selectMaratialStatus(mStatus);
	}
	@Then("User select bithdate as {string}")
	public void user_select_bithdate_as(String bDate) throws Exception 
	{
		emp.selectBirthDate(bDate);
	}
	@Then("User select gender")
	public void user_select_gender() 
	{
		emp.selctGender();
	}
	@Then("Click on detailed info save button")
	public void click_on_detailed_info_save_button() throws InterruptedException 
	{
		emp.clickOnDetailPgeSaveBtn();
		Thread.sleep(5000);
	}
	/*
	@Then("Save successfully message should be displayed")
	public void save_successfully_message_should_be_displayed() 
	{
		boolean flag=emp.verifySaveSuccessfulMsg();
		if(flag==true)
		{
			System.out.println("Record saved sccessfully");
		}
		else
		{
			System.out.println("Record not saved.");
		}
	}
	*/
	@Then("User click on PIM left menu1")
	public void user_click_on_pim_left_menu1() 
	{
		emp.clickOnPimMenu();
	}

	//Search employee name
	@Given("In search box enter wmployee name as {string}")
	public void in_search_box_enter_wmployee_name_as(String name) 
	{
		srch= new SearchEmployee(driver, wait, js);
		srch.setNameInSrchBox(name);
	}
	@When("Click on search button")
	public void click_on_search_button() 
	{
		srch.clickOnSrchBtn();
	}
	@Then("Employee {string} should appear in the gird")
	public void employee_should_appear_in_the_gird(String exptedName)
	{
		boolean flag =srch.verifyNamePresentInGrid(exptedName);
		if(flag == true)
		{
			System.out.println("Name found in the grid");
		}
		else
		{
			System.out.println("Name not found");
		}
	}
	
}
