package RunnerFiles;

import org.testng.annotations.Test;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.CucumberOptions;
@CucumberOptions(features= {"src/test/java/FeaturesFile/"},
glue="stepDefinationsFile",tags="@tag1",
plugin= {
		
		"html:target/cucumber-reports/cucumber.html",
		"json:target/cucumber-reports/cucumberjson.json",
		"junit:target/cucumber-reports/cucumberxml.xml"
}

)
public class NewTest extends AbstractTestNGCucumberTests {
}