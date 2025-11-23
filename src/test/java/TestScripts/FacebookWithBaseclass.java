package TestScripts;

import java.util.Set;

import org.testng.annotations.Test;

import BaseClassUtility.BaseClass;
import ObjectRepository.HomePage;
import ObjectRepository.facebookPage;

public class FacebookWithBaseclass extends BaseClass {
	
	@Test (groups = "regression")
	public void facebookTest() throws InterruptedException {
		Thread.sleep(3000);
		HomePage hp = new HomePage(driver);
		hp.getFacebookButton().click();
		facebookPage fb = new facebookPage(driver);
		
		
		String parentID = driver.getWindowHandle();
		Set<String> allID = driver.getWindowHandles();
		allID.remove(parentID);
		
		for(String id:allID) {
			driver.switchTo().window(id);
			fb.getEmailTF().sendKeys("Pooja@gmail.com");
		}
		
		driver.switchTo().window(parentID);
		driver.navigate().to("https://www.saucedemo.com/inventory.html");
		Thread.sleep(3000);
		
		
	}

}
