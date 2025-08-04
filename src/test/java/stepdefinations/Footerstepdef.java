package stepdefinations;

import org.openqa.selenium.By;

import com.pages.Footer;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import qa.factory.Driverfactory;

public class Footerstepdef {
	
	private Footer footer = new Footer(Driverfactory.getDriver());
	private By aboutamazonlink =By.xpath("//li[@class='nav_first']//a[contains(@href,'medium=footer')]");
	
	
	
	
	@Given("user is on get to know us section")
	public void user_is_on_get_to_know_us_section() {
		footer.scrollToGetToKnowSection();
	}

//	@Then("user click on About Amazon link")
//	public void user_click_on_about_amazon_link() throws InterruptedException {
//	    String aboutamazontitle=footer.aboutamazonlink();
//	    System.out.println(aboutamazontitle);
//	}
	@Then("user click on About Amazon link")
	public void user_click_on_about_amazon_link(){
	    String aboutamazontitle=footer.aboutamazonlink(aboutamazonlink);
	    System.out.println(aboutamazontitle);
	}

	@Then("user click on Careers link")
	public void user_click_on_careers_link() throws InterruptedException {
		String careerslink =footer.carrierslink();
		System.out.println(careerslink);
	    
	}

	@Then("user click on Press Releases link")
	public void user_click_on_press_releases_link() throws InterruptedException {
		String pressreleaselink =footer.pressreleaseslink();
		System.out.println(pressreleaselink);
	}

	@Then("user click on Amazon Science link")
	public void user_click_on_amazon_science_link() throws InterruptedException {
		String amazonsciencelink =footer.amazonsciencelink();
		System.out.println(amazonsciencelink);
	}

}
