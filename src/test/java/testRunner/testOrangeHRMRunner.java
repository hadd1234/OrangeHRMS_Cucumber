package testRunner;


import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		features = {".//Features//orangeHRM.feature",".//Features//orangeHrmEmployee.feature"},
		glue = "stepDefinations",
		dryRun = false
		,
		//monochrome = true,
		plugin = {"pretty", "html:target/cucumber-reports1.html"}
)
public class testOrangeHRMRunner
{

}
