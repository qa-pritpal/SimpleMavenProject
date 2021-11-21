package simple_package;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class GmailTitle {
	
	WebDriver driver;


	@Test
	public void gmailtitleTest() {
	System.setProperty("webdriver.gecko.driver", "C:\\E drive\\Software-imp\\Selenium\\selenium-java-3.14.0\\geckodriver.exe");
	
	driver= new FirefoxDriver();
	driver.get("https://gmail.com/");
	String expectedTitle= "Gmail";
	
	String actualTitle= driver.getTitle();
	
	Assert.assertEquals(expectedTitle, actualTitle, "Wrong title is coming" );
	driver.close();
	}
}
