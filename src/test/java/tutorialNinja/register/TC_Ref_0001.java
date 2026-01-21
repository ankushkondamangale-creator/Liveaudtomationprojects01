package tutorialNinja.register;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TC_Ref_0001 {
 
	public WebDriver driver;
	
	@Test
	public void registeraccount() {
		
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		
		driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(3, TimeUnit.SECONDS);
		driver.manage().window().maximize();
		
		driver.get("https://tutorialsninja.com/demo/");
		
		driver.findElement(By.xpath("//span[text()='My Account']")).click();
		driver.findElement(By.linkText("Register")).click();
		driver.findElement(By.xpath("//input[@id='input-firstname']")).sendKeys("Ankush");
		driver.findElement(By.name("lastname")).sendKeys("Kondamangale");
		driver.findElement(By.id("input-email")).sendKeys("Ankush180120261438@gmail.com");
		driver.findElement(By.id("input-telephone")).sendKeys("12345");
		driver.findElement(By.xpath("//input[@name= 'password']")).sendKeys("Ankush123");
		driver.findElement(By.xpath("//input[@name= 'confirm']")).sendKeys("Ankush123");
		driver.findElement(By.xpath("//input[@type= 'checkbox']")).click();
		driver.findElement(By.xpath("//input[@type='submit']")).click();

	}

}
