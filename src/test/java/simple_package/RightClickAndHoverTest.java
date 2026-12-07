package simple_package;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class RightClickAndHoverTest {
	
	@Test
	public void rightClickHover() throws InterruptedException
	{
		//System.setProperty("webdriver.chrome.driver", "C:\\E drive\\Software-imp\\chromedriver_win32\\chromedriver.exe");
		ChromeOptions cop= new ChromeOptions();
		cop.addArguments("--headless=new");
		WebDriver driver= WebDriverManager.chromedriver().capabilities(cop).create();	
		driver.get("https://www.google.com/");
		
		WebElement apps= driver.findElement(By.xpath("//a[@href='https://www.google.co.in/intl/en/about/products']"));
		WebElement searchBox= driver.findElement(By.xpath("//div[@class='FPdoLc T14B5e']/descendant::input[@value='Google Search']"));
		
		new Actions(driver)
		
		.moveToElement(apps)
		.contextClick(searchBox).perform();
		
		driver.close();
		driver.quit();
		
	}

}
