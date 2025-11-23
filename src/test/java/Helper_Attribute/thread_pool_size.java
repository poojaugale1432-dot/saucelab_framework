package Helper_Attribute;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class thread_pool_size {
	WebDriver driver;
	
	@Test(invocationCount = 5,threadPoolSize = 2) 
	public void insta() {
		driver= new ChromeDriver();
		driver.get("https://www.instagram.com/");
		Reporter.log("insta executed",true);
		driver.close();
	}

}
