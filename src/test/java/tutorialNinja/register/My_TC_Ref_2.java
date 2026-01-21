package tutorialNinja.register;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class My_TC_Ref_2 {
 
	public WebDriver driver;
	
	@Test
	public void registeraccount() {
		
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		
		driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(3, TimeUnit.SECONDS);
		driver.manage().window().maximize();
		
		driver.get("https://www.google.com/");
		
		driver.findElement(By.id("APjFqb")).sendKeys("W3 school");
		
		driver.findElement(By.xpath("(//input[@class= 'gNO89b']) [position()=2]")).sendKeys(Keys.ENTER);

	}

}
