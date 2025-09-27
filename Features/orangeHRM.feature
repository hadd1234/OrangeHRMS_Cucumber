Feature: OrangeHRM
Scenario: Successful login with valid credentails
	Given Launch chrome browser
	When User enter "Admin" as username and "admin123" as password
	And Click on login button
	Then Page title should be "OrangeHRM"
	Then User should get redirect to "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index" url
Scenario: Logout OrangeHRM
	Given Click on user profile dropdown
	When User click on logout link
	Then User should get redirect to "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login" url
	And Close the browser
Scenario Outline: Login  DataDriven
	Given Launch chrome browser
	When User enter "<userId>" as username and "<passward>" as password
	And Click on login button
	Then Page title should be "OrangeHRM"
	Then User should get redirect to "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index" url
	And Click on user profile dropdown
	When User click on logout link
	Then User should get redirect to "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login" url
	And Close the browser
	
Examples:
|userId|passward|
|Admin|admin123|
|Admin1|admin123|