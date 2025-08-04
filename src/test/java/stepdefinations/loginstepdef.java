package stepdefinations;

import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.WebElement;

import com.pages.Loginpage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import qa.factory.Driverfactory;

public class loginstepdef {
	String title;
	String url;

	private Loginpage loginpage = new Loginpage(Driverfactory.getDriver());

	@Given("User is on login page")
	public void user_is_on_login_page() {
		Driverfactory.getDriver().get("https://www.amazon.in/");
	}

	@When("User gets the title of the page")
	public void user_gets_the_title_of_the_page() throws InterruptedException {
		title = loginpage.getLoginPageTitle();
		System.out.println("page title is " + title);
	}

	@Then("Page title should be {string}")
	public void page_title_should_be(String expectedTitle) {
		Assert.assertTrue(title.contains(expectedTitle));
	}

// search functionality stepdefs

	@When("User enters {string} in search bar")
	public void user_enters_text_in_Search_bar(String productName) {

		loginpage.enter_text(productName);
	}

	@When("click on the search option")
	public void click_on_the_search_option() {
		loginpage.search();
	}

	@Then("user should see list realated to laptops page")
	public void user_should_see_list_realated_to_laptops_page() {
		title = loginpage.getlistoflaptoppagetitle();
		System.out.println("login page title is " + title);
	}

//language toggle button functionality

	@When("User hover on the language toggle button")
	public void User_hover_on_the_language_toggle_button() {
		loginpage.hoveronlanguagetogglebutton();
	}

	@Then("User shoud see list of languages available")
	public void User_shoud_see_list_of_languages_available() {
		List<WebElement> languages = loginpage.languagelist();

	}

	@Then("User click on the {string}")
	public void User_click_on_the(String expectedlanguage) {
		loginpage.selectinglanguage(expectedlanguage);
	}

// Amazon logo clickable
	@When("User click on amazon logo")
	public void User_click_on_amazon_logo() {
		url = loginpage.clickonlogo();
	}

	@Then("user should be redirect to homepage url should be {string}")
	public void user_should_be_redirect_to_homepage(String expurl) {
		System.out.println(url);
		Assert.assertEquals(url, expurl);
	}

// udating loaction.

	@When("User click on amazon update location")
	public void user_click_on_amazon_update_location() {
		loginpage.clickOnIpdateLogo();
	}

	@Then("Usen enters pin code as {string}")
	public void Usen_enters_pin(String pincode) {
		loginpage.pincodetextbox(pincode);
	}

	@Then("Click on apply button")
	public void Click_on_apply_button() {
		loginpage.clickonapplybutton();
//		loginpage.checkupdatedlocation();
	}
	
	@Then("User should see the validation as {string}")
	public void user_should_see_validationerror(String validationerror) {
		System.out.println("into the method");
		System.out.println(validationerror);
		loginpage.validationError();
	}
	
	@Then("User enters on cancle button")
	public void User_enters_on_cancle_button() {
		loginpage.canclingpopup();
		
	}
	@When("User click on selecting categories dropdown")
	public void User_click_on_selecting_categories_dropdown() {
		loginpage.clickOnCategoriesDropdown();
	}
	
	@Then("User will select value{string}")
	public void User_will_select_value(String expvalue) {
		loginpage.selectingvalue(expvalue);
		
	}
	
   @Then("User verifies selected value")
   public void User_verifies_selected_value() {
	   
	   String selectedValue =loginpage.verifyingvalue();
	   System.out.println(selectedValue);
   }
   
 
	
	
	
	
	
	
}
