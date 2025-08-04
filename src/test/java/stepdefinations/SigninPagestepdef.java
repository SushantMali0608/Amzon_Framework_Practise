package stepdefinations;

import com.pages.Loginpage;
import com.pages.SigninPage;

import io.cucumber.java.en.Then;
import qa.factory.Driverfactory;

public class SigninPagestepdef {
	
	private SigninPage signinpage = new SigninPage(Driverfactory.getDriver());
	
	@Then("Click on signin and account list btn")
	public void click_on_signin_and_account_list_btn() {
	    signinpage.clickonSigninandaccountlistbtn();
	}

	@Then("user enter the {string}")
	public void user_enter_the(String mbno) {
	    signinpage.enterMbNumber(mbno);
	}

	@Then("User click on continue btn")
	public void user_click_on_continue_btn() {
	   signinpage.clicOnContinuebtn();
	}

	@Then("user enters {string}")
	public void user_enters(String password) {
		 signinpage.enterpassword(password);
	}
	@Then("user click on signin btn")
	public void user_click_on_signin_btn() {
		signinpage.clickonsigninbtn();
	} 
	@Then("click on conditions of use link")
	public void click_on_conditions_of_use_link() {
		signinpage.clickonconditonsofuselink();
	}
	@Then("click on privacy notice link")
	public void click_on_privacy_notice_link() {
		signinpage.clickonprivacynoticelink();
	}
	
	@Then("click on create a free business account")
	public void click_on_create_a_free_business_account() {
		signinpage.clickOnCreateBussinessaccountlink();
	}

}
