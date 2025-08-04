package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Footer {
	
	private WebDriver driver;
	private By gettoknow = By.xpath("//div[text()='Get to Know Us']");
	private By aboutamazonlink =By.xpath("//li[@class='nav_first']//a[contains(@href,'medium=footer')]");
	private By careerslink = By.xpath("//a[text()='Careers']");
	private By pressreleaseslink = By.xpath("//a[text()='Press Releases']");
	private By amazonsciencelink = By.xpath("//a[text()='Amazon Science']");
	
	
	public Footer(WebDriver driver) {
		this.driver = driver;
	}
	
	public void scrollToGetToKnowSection() {
		Actions actions = new Actions(driver);
		WebElement gettoknowsection = driver.findElement(gettoknow);
		actions.moveToElement(gettoknowsection).perform();
		
		
	}
	public String aboutamazonlink(By locator){
		driver.findElement(locator).click();
		String redirectedurl= driver.getTitle();
		driver.navigate().back();
		WebDriverWait wait = new WebDriverWait(driver, 10);
		wait.until(ExpectedConditions.visibilityOfElementLocated(careerslink));
		return redirectedurl;
		
		
	}
	public String carrierslink() throws InterruptedException {
		driver.findElement(careerslink).click();;
		String redirectedurl= driver.getTitle();
		driver.navigate().back();
		WebDriverWait wait = new WebDriverWait(driver, 10);
		wait.until(ExpectedConditions.visibilityOfElementLocated(pressreleaseslink));
		return redirectedurl;
	
	}
	public String pressreleaseslink() throws InterruptedException {
		driver.findElement(pressreleaseslink).click();;
		String redirectedurl= driver.getTitle();
		driver.navigate().back();
		WebDriverWait wait = new WebDriverWait(driver, 10);
		wait.until(ExpectedConditions.visibilityOfElementLocated(amazonsciencelink));
		return redirectedurl;
	
	}
	public String amazonsciencelink() throws InterruptedException {
		driver.findElement(amazonsciencelink).click();;
		Thread.sleep(2000);
		String redirectedurl= driver.getTitle();
		driver.navigate().back();
		return redirectedurl;
	}
	
	
}

