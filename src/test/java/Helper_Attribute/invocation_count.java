package Helper_Attribute;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class invocation_count {
	WebDriver driver;
	 @Test(invocationCount = 3)
	 public void Amazon() {
		 driver=new ChromeDriver();
		 driver.get("https://www.amazon.in/");
		 Reporter.log("Amazon executed");
		 driver.close();
	 }
	 
	 @Test(invocationCount = 2)
	 public void Flipkart() {
		 driver= new ChromeDriver();
		 driver.get("https://www.flipkart.com/");
		 Reporter.log("Flipkart executed");
		 driver.close();
	 }

}
