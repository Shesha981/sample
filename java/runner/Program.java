package runner;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Program {

	WebDriver driver;
	
	@Given("browser is open")
	public void browser_is_open() {
		driver=new ChromeDriver();
	    driver.manage().window().maximize();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	    // Write code here that turns the phrase above into concrete actions
	    //throw new io.cucumber.java.PendingException();
	}

	@Given("user is on The Times of India page")
	public void user_is_on_the_times_of_india_page() {
		driver.navigate().to("https://timesofindia.indiatimes.com/");
	    // Write code here that turns the phrase above into concrete actions
	    //throw new io.cucumber.java.PendingException();
	}

	@When("user selects language in search page")
	public void user_selects_language_in_search_page() {
	    WebElement hindiLang = driver.findElement(By.xpath("//div[contains(@class, 'lang_selection')]//a[text()='हिन्दी']"));
        hindiLang.click();
        driver.findElement(By.xpath("//a[contains(text(),'hindi')]")).click();
	    // Write code here that turns the phrase above into concrete actions
	    //throw new io.cucumber.java.PendingException();
	}

	@Then("user is navigated to the selected language search results")
	public void user_is_navigated_to_the_selected_language_search_results() {
        System.out.println("Language switched to Hindi.");
        driver.quit();

	    // Write code here that turns the phrase above into concrete actions
	    //throw new io.cucumber.java.PendingException();
	}

}
    
  