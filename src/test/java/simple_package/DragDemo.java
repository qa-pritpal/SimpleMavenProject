package simple_package;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DragDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.firefoxdriver().setup();
		WebDriver driver= new FirefoxDriver();
		driver.get("https://demoqa.com/droppable");
		
		Actions act= new Actions(driver);
		act.clickAndHold(driver.findElement(By.id("draggable"))).release(driver.findElement(By.id("droppable")));

	}

}
