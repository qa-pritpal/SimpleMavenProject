package simple_package;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class GmailTitleTest {

	WebDriver driver;

	@Test
	public void gmailtitleTest() {
		// System.setProperty("webdriver.gecko.driver", "C:\\E
		// drive\\Software-imp\\Selenium\\selenium-java-3.14.0\\geckodriver.exe");
		FirefoxOptions fop = new FirefoxOptions();
		fop.addArguments("--headless");
		driver= WebDriverManager.firefoxdriver().capabilities(fop).create();
		//driver=  = new FirefoxDriver();

		driver.get("https://gmail.com/");
		String expectedTitle = "Gmail";

		String actualTitle = driver.getTitle();

		Assert.assertEquals(expectedTitle, actualTitle, "Wrong title is coming");
		// driver.close();
		driver.quit();

	}
}
