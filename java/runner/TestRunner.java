package runner;



import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
//import io.cucumber.testng.AbstractTestNGCucumberTests;




@RunWith(Cucumber.class)
@CucumberOptions(features="src/test/resources/feature2",
glue= {"runner"},monochrome=true,plugin= {"pretty","html:target/HtmlReports.html","json:target/JSONReports"})
public class TestRunner 	{
	
}
