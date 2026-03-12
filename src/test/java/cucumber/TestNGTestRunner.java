package cucumber;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features="src\\test\\java\\cucumber", glue="\\StepDefination", monochrome = true, plugin="html:Reports/AshutoshReport.html")
public class TestNGTestRunner extends AbstractTestNGCucumberTests{

}
