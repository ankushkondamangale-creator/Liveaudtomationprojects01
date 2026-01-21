package myfirstDemo;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class LaunchBrowser {
    
	// public String baseurl = "https://www.lambdatest.com/";
	
	public WebDriver driver;
	
	@BeforeTest
	public void setprop() {
		
	    System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		
		driver = new ChromeDriver(); 
		
		driver.get("https://www.lambdatest.com/");
		
	}
	
	@Test
	public void myTest() {
		
		// System.out.println("Hello world");
		
		
		String title = driver.getTitle();
		
		System.out.println(title);
		
		
	}
	
	@AfterTest
	public void tearDown() {
	driver.quit();
		
	}
}