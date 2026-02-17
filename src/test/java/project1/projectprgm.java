package project1;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.*;

public class projectprgm {

    WebDriver driver;
    WebDriverWait wait;

    @Given("User is on Instagram login page")
    public void user_is_on_instagram_login_page() {
        // Initializing driver and navigating to Mercury Travels
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.mercurytravels.co.in/");
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @When("User logs in and searches for {string}")
    public void user_logs_in_and_searches_for(String searchTerm) {
        // Step: Click Customer Login -> Register
        WebElement customerLogin = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("(//a[contains(text(),'Customer Login')])[2]")));
        Actions action = new Actions(driver);
        action.moveToElement(customerLogin).perform();
        
        driver.findElement(By.linkText("Register")).click();

        // Fill Registration Data
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("acc_first_name")));
        driver.findElement(By.id("acc_first_name")).sendKeys("sheshaAV2");
        driver.findElement(By.id("acc_last_name")).sendKeys("kamalaAV4");
        driver.findElement(By.id("acc_user_email")).sendKeys("sheshaAVkamalavasini@gmail.com");
        driver.findElement(By.id("acc_user_password")).sendKeys("TCSAV@123");
        driver.findElement(By.id("acc_user_passconf")).sendKeys("TCSAV@123");
        driver.findElement(By.id("acc_mobile_no")).sendKeys("9876543297");
        
        // Click Register Button
        driver.findElement(By.xpath("//button[contains(text(),'Register')]")).click();
    }

    @And("User takes a screenshot of Flipkart results")
    public void user_takes_screenshot()throws InterruptedException {
        // 1. Close the popup 'x' immediately after registration
        try {
            WebElement closePopup = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[@class='close' and @data-dismiss='modal']")));
            closePopup.click();
            System.out.println("Registration popup closed.");
        } catch (Exception e) {
            System.out.println("Popup not found, proceeding.");
            
        }
        
        // 2. Immediate page reload as requested
        Thread.sleep(1000);
        driver.navigate().refresh();
        System.out.println("Page reloaded immediately.");
    }

    @Then("User switches to a new window and searches {string} on Google")
    public void reload_and_navigate_to_login(String searchTerm) {
        // Placeholder as per your feature file structure
        System.out.println("Ready to start Login sequence.");
    }

    @And("User captures the image and attempts to post on Instagram")
    public void user_logs_in_with_credentials() {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // 1. Click the "Got it!" button on the cookie banner first
        try {
            WebElement gotItBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Got it!']")));
            gotItBtn.click();
            System.out.println("Clicked 'Got it!' banner.");
        } catch (Exception e) {
            System.out.println("Cookie banner not found, continuing...");
        }

        // 2. Hover over Customer Login
        WebElement customerLogin = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("(//a[contains(text(),'Customer Login')])[2]")));
        Actions action = new Actions(driver);
        action.moveToElement(customerLogin).perform();

        // 3. Click 'User Login' using JavaScript (more reliable for dropdowns)
        WebElement userLoginLink = wait.until(ExpectedConditions.presenceOfElementLocated(By.linkText("User Login")));
        js.executeScript("arguments[0].click();", userLoginLink);

        // 4. WAIT for the modal and enter credentials
        // Based on your screenshot, the fields are inside the 'Sign in to Mercury Travel Securely' box
        WebElement emailField = wait.until(ExpectedConditions.elementToBeClickable(By.id("user_login_email")));
        emailField.clear();
        emailField.sendKeys("sheshaAVkamalavasini@gmail.com");

        WebElement passwordField = driver.findElement(By.id("user_login_password"));
        passwordField.clear();
        passwordField.sendKeys("TCSAV@123");

        // 5. Click the red 'LOG IN' button
        WebElement loginBtn = driver.findElement(By.xpath("//button[contains(text(),'Log in')]"));
        js.executeScript("arguments[0].click();", loginBtn);
        
        System.out.println("Successfully clicked Log In!");
    }
}
//WebDriver driver;
		
		
		//@Given("User is on Instagram login page")
		//public void user_is_on_instagram_login_page() throws InterruptedException,IOException {
			//driver=new ChromeDriver();
			//driver.manage().window().maximize();
			//driver.navigate().to("https://www.mercurytravels.co.in/indian-holidays");
			//WebElement userField = driver.findElement(By.id("flights"));
			//userField.click();
			//WebElement passwordField = driver.findElement(By.xpath("//input[@class='active']"));
			//passwordField.click();
			//driver.findElement(By.linkText("Images")).click();
			//driver.findElement(By.name("q")).sendKeys("Mercery Travels");
			//driver.findElement(By.name("q")).sendKeys(Keys.ENTER);
			//Thread.sleep(1000);

//			/*File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
//			FileUtils.copyFile(src,new File("/home/labuser/Desktop/Project/TCS.png"));
//			Thread.sleep(2000);*/
			//String window=driver.getWindowHandle();
			//driver.switchTo().newWindow(WindowType.TAB);
			//driver.get("https://www.google.com/search?q=Mercery+Travels&sca_esv=04aa8d85dd72ea04&source=hp&ei=AlCNaYSuDIWfseMP69KTiQs&iflsig=AFdpzrgAAAAAaY1eEmcuFhOsmBJYGBdh2fGesKhrD-JR&ved=0ahUKEwiEt9aQiNOSAxWFT2wGHWvpJLEQ4dUDCCg&uact=5&oq=Mercery+Travels&gs_lp=Egdnd3Mtd2l6Ig9NZXJjZXJ5IFRyYXZlbHNIPVAAWBhwAHgAkAEAmAEAoAEAqgEAuAEDyAEA-AEBmAIAoAIAmAMAkgcAoAcAsgcAuAcAwgcAyAcAgAgA&sclient=gws-wiz&sei=QVCNaZnDJtSaseMP9frpuQk&zx=1770868803878&no_sw_cr=1");
			//instagram
			//String window1=driver.getWindowHandle();
			//driver.switchTo().newWindow(WindowType.TAB);
		
			
			  //      driver.get("https://www.mercurytravels.co.in/indian-holidays");

			//WebElement userField = driver.findElement(By.id("_R_32d9lplcldcpbn6b5ipamH1_"));
	        //userField.sendKeys("project_capstone1");

	       /* WebElement passwordField = driver.findElement(By.xpath("//input[@class='x1i10hfl xggy1nq xtpw4lu x1tutvks x1s3xk63 x1s07b3s x1a2a7pz xjbqb8w x1v8p93f x1o3jo1z x16stqrj xv5lvn5 x1ejq31n x18oe1m7 x1sy0etr xstzfhl x972fbf x10w94by x1qhh985 x14e42zd x9f619 xzsf02u x1lliihq x15h3p50 x10emqs4 x1vr9vpq x1iyjqo2 x10d0gm4 x1fhayk4 x16wdlz0 x3cjxhe xe9ewy2 x11lt19s xeuugli xlyipyv x1hcrkkg xfvqz1d x12vv892 x1hu168l xttzon8 x1sfh74k x3fqe8q x185fvkj x1p97g3g xmtqnhx x11ig0mb xgmu6d7 x1quw8ve xx0ingd xp5op4 x1y44fgy xdzva22 xs8nzd4 x1fzehxr xha3pab']"));
	        passwordField.sendKeys("selenium@123");

	       
	        WebElement loginButton = driver.findElement(By.xpath("//span[@class='x1lliihq x193iq5w x6ikm8r x10wlt62 xlyipyv xuxw1ft']"));
	        loginButton.click();
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
*/
	     // Scroll to bottom where language option is present
	/*     JavascriptExecutor js = (JavascriptExecutor) driver;
	     js.executeScript("window.scrollTo(0, document.body.scrollHeight)");

	     // Click English dropdown
	     wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[text()='English']"))).click();

	     // Click Hindi option
	     wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[text()='हिन्दी']"))).click();*/
	     // Thread.sleep(8000);
	      //WebElement homeBtn=driver.findElement(By.xpath("//a[.//svg[@aria-label='Home']]"));
	      //JavascriptExecutor js=(JavascriptExecutor)driver;
		   //js.executeScript("arguments[0].click();", homeBtn);
	      //WebElement saveInfo=driver.findElement(By.xpath("//div[text()='Save info']"));
	      //WebElement saveInfo=driver.findElement(By.xpath("//buuton*[text()='Save info']"));
	      //saveInfo.click();
	        
	      //Thread.sleep(10000);
	      //WebElement button=driver.findElement(By.xpath("//div[@role='menuitem']//svg[@aria-label='New post']"));
	      //JavascriptExecutor js=(JavascriptExecutor)driver;
	     // js.executeScript("arguments[0].click();", button);
	      
	        
	        //WebElement button=driver.findElement(By.xpath("[//*[local-name()='svg']//*[local-name()='New post']")); button.click();
	       // (By.xpath("//*[local-name()='svg']//*[local-name()='path']"));
	      //*[local-name()='svg' and @title='New post']

	        //WebElement createbutton = driver.findElement(By.xpath("//*[local-name()='svg' and @title='New post']"));
	        //createbutton.click();
	        
	        //"//a[.//svg[@title='New post']]"

	        //JavascriptExecutor js = (JavascriptExecutor) driver;
	        //js.executeScript("arguments[0].click();", createbutton);
	       
	        /*driver.findElement(By.linkText("New post")).click();
	      
	        
	       WebElement searchbutton=driver.findElement(By.xpath("//span[@class='html-span xdj266r x14z9mp xat24cr x1lziwak xexx8yu xyri2b x18d9i69 x1c1uobl x1hl2dhg x16tdsg8 x1vvkbs x4k7w5x x1h91t0o x1h9r5lt x1jfb8zj xv2umb2 x1beo9mf xaigb6o x12ejxvf x3igimt xarpa2k xedcshv x1lytzrv x1t2pt76 x7ja8zs x1qrby5j']"));
	        searchbutton.click();*/

		    // Write code here that turns the phrase above into concrete actions
		

	//	@When("User logs in and searches for {string}")
		//public void user_logs_in_and_searches_for(String string) {
		    // Write code here that turns the phrase above into concrete actions
		//}

		//@When("User takes a screenshot of Flipkart results")
		//public void user_takes_a_screenshot_of_flipkart_results() {
		    // Write code here that turns the phrase above into concrete actions
		//}
		//@Then("User switches to a new window and searches {string} on Google")
		//public void user_switches_to_a_new_window_and_searches_on_google(String string) {
		    // Write code here that turns the phrase above into concrete actions
		//}

		//@Then("User captures the image and attempts to post on Instagram")
		//public void user_captures_the_image_and_attempts_to_post_on_instagram() {
		    // Write code here that turns the phrase above into concrete actions
		//}
