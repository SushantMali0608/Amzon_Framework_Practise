package com.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Loginpage {

	private WebDriver driver;

	private By emailID = By.id("");
	private By password = By.id("");
	private By searchbox = By.id("twotabsearchtextbox");
	private By submit = By.id("nav-search-submit-button");
	private By togglebtn = By.id("icp-nav-flyout");
	private By languagelist = By.xpath("//div[@id='nav-flyout-icp']//a");
	private By logo = By.id("nav-logo-sprites");
	private By location = By.id("nav-global-location-popover-link");
	private By pincodetextbox = By.xpath("//input[@id='GLUXZipUpdateInput']");
	private By locationpopup = By.id("a-popover-1");
	private By applybtn = By.id("GLUXZipUpdate");
	private By validationerror = By.xpath("//div[contains(text(),'Please enter a valid pincode')]");
	private By canclebtn = By.xpath("//button[@data-action='a-popover-close']");
	private By searchdropdown =By.id("nav-search-dropdown-card");
	private By categorieslist =By.id("searchDropdownBox");
	private By dropdownselectedvalue = By.id("nav-search-label-id");
	List<WebElement> languages;

	public Loginpage(WebDriver driver) {
		this.driver = driver;
	}

	public String getLoginPageTitle() throws InterruptedException{
		System.out.println(driver.getTitle());
		return driver.getTitle();
	}

	public void enter_text(String product) {
		driver.findElement(searchbox).sendKeys(product);
	}

	public void search() {
		driver.findElement(submit).click();
	}

	public String getlistoflaptoppagetitle() {
		return driver.getTitle();
	}

	public void hoveronlanguagetogglebutton() {
		Actions actions = new Actions(driver);
		WebElement languageMenu = driver.findElement(togglebtn);
		actions.moveToElement(languageMenu).perform();
		;

	}

	public List<WebElement> languagelist() {
		WebDriverWait wait = new WebDriverWait(driver, 10);
		wait.until(ExpectedConditions.visibilityOfElementLocated(languagelist));
		languages = driver.findElements(languagelist);
		return languages;
	}

	public void selectinglanguage(String Explanguage) {

		for (WebElement language : languages) {
			String lang = language.getAttribute("href").split("=")[1];
			System.out.println(lang);
			if (lang.contains(Explanguage)) {
				language.click();
			}
		}

	}

	public String clickonlogo() {
		driver.findElement(logo).click();
		String homepageurl = driver.getCurrentUrl();
		System.out.println(homepageurl);
		return homepageurl;

	}

	public void clickOnIpdateLogo() {
		driver.findElement(location).click();

	}

	public void pincodetextbox(String pincode) {
		WebDriverWait wait = new WebDriverWait(driver, 10);
		wait.until(ExpectedConditions.visibilityOfElementLocated(pincodetextbox));
		driver.findElement(pincodetextbox).click();
		driver.findElement(pincodetextbox).sendKeys(pincode);
	}

	public void clickonapplybutton() {
		driver.findElement(applybtn).click();
	}

	public void checkupdatedlocation() {
		String updatedlocation = driver.findElement(location).getText();
		System.out.println(updatedlocation);
	}

	public void validationError() {
		WebDriverWait wait = new WebDriverWait(driver,5);
		 wait.until(ExpectedConditions.visibilityOfElementLocated(validationerror));
		 String error =driver.findElement(validationerror).getText();
		System.out.println(error);

	}
	public void canclingpopup() {
		WebDriverWait wait = new WebDriverWait(driver, 10);
		wait.until(ExpectedConditions.visibilityOfElementLocated(pincodetextbox));
		driver.findElement(canclebtn).click();
		
	}
	
	public void clickOnCategoriesDropdown() {
		driver.findElement(searchdropdown).click();
	}
	
	public void selectingvalue(String expvalue) {
//		WebDriverWait wait = new WebDriverWait(driver, 10);
//		wait.until(ExpectedConditions.visibilityOfElementLocated(categorieslist));
//		WebElement dropdownlist =driver.findElement(categorieslist);
	   Select dropdown =new Select(driver.findElement(categorieslist));
	   dropdown.selectByValue(expvalue);
	}
	
	public String verifyingvalue() {
		String selectedvalue =driver.findElement(dropdownselectedvalue).getText();
//		System.out.println(selectedvalue);
		return selectedvalue;
		
	}
	
}
