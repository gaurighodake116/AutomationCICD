package AutomationFramework.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

//CucumberOptions: annotation in Cucumber used in a test runner class to configure how tests run, feature files path (features), step definitions (glue), filter by tags (tags), generate reports (plugin), and control execution flow (like dryRun), acting like a settings file for your test suite within the IDE. 
//monochrome attribut: gives results in readable format
//plugins= for reporting, what kind of report and where it needs to store

/*AbstractTestNGCucumberTests class: 
base class provided by Cucumber that allows you to run Cucumber feature files using TestNG.
Cucumber by itself does not know how to run using TestNG.
to provide seamless integration with cucumber created this class. 
this class has many wrappers which cucumber can understand and run code with TestNG
*/

@CucumberOptions(
		features="src/test/java/cucumber", 
		glue="AutomationFramework.stepDefinitions", 
		monochrome=true, tags = "ErrorValidation", plugin= {"html:target/cucumber.html"})
public class TestNGRunner extends AbstractTestNGCucumberTests{

}

