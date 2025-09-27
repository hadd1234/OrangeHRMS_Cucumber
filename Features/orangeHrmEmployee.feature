Feature: OrangeHRM_PIM
Background:
	Given Launch chrome browser
	When User enter "Admin" as username and "admin123" as password
	And Click on login button
	Then Page title should be "OrangeHRM"
	And User should get redirect to "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index" url
Scenario: Add new employee
	Given  User click on PIM left menu
	Then click on add employee button
	Then User upload profile image
	Then  User enter first name as "CPKFCCREC"
	Then User enter middle name as "A"
	Then user enter last name as "VKLLCVFdR"
	And Click on basic info save button
	Then User should redirect to "viewPersonalDetails" link
	Then User enter other id as "1122233"
	Then User enter driving License number as "LI12345689"
	Then User enter driving license date as "11/June/2026"
	Then User select nationality as "Indian"
	Then USer select marital status as "Married"
	Then User select bithdate as "09/October/2010"
	Then User select gender
	And Click on detailed info save button
#	Then Save successfully message should be displayed
	And User click on PIM left menu1
	Given Click on user profile dropdown
	When User click on logout link
	Then User should get redirect to "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login" url
	And Close the browser
Scenario: Logout OrangeHRM
	Given Click on user profile dropdown
	When User click on logout link
	Then User should get redirect to "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login" url
	And Close the browser