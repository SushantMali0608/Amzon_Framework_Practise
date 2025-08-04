package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SigninPage {

	private WebDriver driver;
	private By accountlistbtn = By.id("nav-link-accountList");
	private By mbnotextbox =By.id("ap_email_login");
	private By password = By.id("ap_password");
	private By signinbtn = By.id("signInSubmit");
	private By continuebtn =By.xpath("//input[@aria-labelledby='continue-announce']");
	private By conditionstouselink =By.xpath("//p[@class='a-spacing-top-medium a-size-small legal-text']//a[1]");
	private By privacynoticelink =By.xpath("//p[@class='a-spacing-top-medium a-size-small legal-text']//a[2]");
	private By bussineesaccountlink =By.id("ab-registration-ingress-link");

	public SigninPage(WebDriver driver) {
		this.driver = driver;
	}

	public void clickonSigninandaccountlistbtn(){
		driver.findElement(accountlistbtn).click();
		System.out.println(driver.getTitle());
	}
	
	public void enterMbNumber(String mbno) {
		driver.findElement(mbnotextbox).sendKeys(mbno);
		
	}
	
	public void enterpassword(String passward) {
		WebDriverWait wait = new WebDriverWait(driver, 5);
		wait.until(ExpectedConditions.visibilityOfElementLocated(password));
		driver.findElement(password).sendKeys(passward);
	}
	public void clicOnContinuebtn() {
		
		driver.findElement(continuebtn).click();
	}
	public void clickonsigninbtn() {
		driver.findElement(signinbtn).click();
	}
	 public void clickonconditonsofuselink() {
		 WebDriverWait wait = new WebDriverWait(driver, 10);
			wait.until(ExpectedConditions.visibilityOfElementLocated(conditionstouselink));
		 driver.findElement(conditionstouselink).click();
	 }
	 public void clickonprivacynoticelink() {
		 WebDriverWait wait = new WebDriverWait(driver, 10);
			wait.until(ExpectedConditions.visibilityOfElementLocated(privacynoticelink));
		 driver.findElement(privacynoticelink).click();
	 }
	 
	 public void clickOnCreateBussinessaccountlink() {
		 WebDriverWait wait = new WebDriverWait(driver, 10);
			wait.until(ExpectedConditions.visibilityOfElementLocated(privacynoticelink));
		 driver.findElement(bussineesaccountlink).click();
	 }

}
