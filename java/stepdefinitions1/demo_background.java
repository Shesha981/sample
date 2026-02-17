package stepdefinitions1;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class demo_background {

@Given("testcase1")
public void testcase1() {
    // Write code here that turns the phrase above into concrete actions
     System.out.println("testcase1");
}

@Given("testcase6")
public void testcase6() {
    // Write code here that turns the phrase above into concrete actions
	System.out.println("testcase6");
}

@When("testcase2")
public void testcase2() {
    // Write code here that turns the phrase above into concrete actions
	System.out.println("testcase2");
}

@Then("testcase3")
public void testcase3() {
    // Write code here that turns the phrase above into concrete actions
	System.out.println("testcase3");
}

@When("testcase4")
public void testcase4() {
    // Write code here that turns the phrase above into concrete actions
	System.out.println("testcase4");
}

@Then("testcase5")
public void testcase5() {
    // Write code here that turns the phrase above into concrete actions
	System.out.println("testcase5");
}


}
