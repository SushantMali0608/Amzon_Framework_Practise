package qa.factory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Driverfactory {

	public WebDriver driver;
	
	public static ThreadLocal<WebDriver> tldriver =new ThreadLocal<>();
	public WebDriver init_driver(String browser) {
		System.out.println("Browser value is" + browser);
		
		if(browser.equals("chrome")) {
			System.setProperty("webdriver.chrome.driver", "/usr/local/bin/chromedriver");
//			WebDriverManager.chromedriver().setup();
			tldriver.set(new ChromeDriver());
		}
		else if (browser.equals("edge")) {
			WebDriverManager.edgedriver().setup();
			tldriver.set(new EdgeDriver());
		}
		else {
			System.out.println("enter correct browser");
		}
		getDriver().manage().deleteAllCookies();
		getDriver().manage().window().maximize();
		return getDriver();
	}

public static synchronized WebDriver getDriver() {
	return tldriver.get();
}
}
