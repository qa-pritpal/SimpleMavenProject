package simple_package;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class RightClickAndHoverTest {
	
	@Test
	public void rightClickHover() throws InterruptedException
	{
		ChromeOptions cop = new ChromeOptions();
		cop.addArguments("--headless=new");
		WebDriver driver = WebDriverManager.chromedriver().capabilities(cop).create();
		try {
			driver.get("https://www.google.com/");
			
			WebElement apps = driver.findElement(By.xpath("//a[@href='https://www.google.co.in/intl/en/about/products']"));
			WebElement searchButton = driver.findElement(By.xpath("//div[@class='FPdoLc T14B5e']/descendant::input[@value='Google Search']"));
			
			// Preserve the existing hover and right-click action.
			new Actions(driver)
				.moveToElement(apps)
				.contextClick(searchButton)
				.perform();
			
			// Enter a query in Google's search field and submit it.
			WebElement searchField = driver.findElement(By.name("q"));
			searchField.click();
			searchField.sendKeys("Testing Search", Keys.ENTER);
		} finally {
			driver.quit();
		}
	}

}
