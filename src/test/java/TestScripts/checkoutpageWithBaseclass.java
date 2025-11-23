package TestScripts;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import BaseClassUtility.BaseClass;
import ObjectRepository.HomePage;
import ObjectRepository.checkOutPage;
import ObjectRepository.yourCartPage;
import Utilities.ExcelUtility;

public class checkoutpageWithBaseclass extends BaseClass {
	
	@Test (groups = "smoke")
	public void checkoutpageTest() throws InterruptedException, EncryptedDocumentException, IOException {
		HomePage hp = new HomePage(driver);
		hp.getStore().click();
		Thread.sleep(2000);
		yourCartPage yp = new yourCartPage(driver);
		yp.getCheckout_button().click();
		
		ExcelUtility eutil = new ExcelUtility();
		String Firstname = eutil.getdatafromExcelFile("Sheet1", 0, 1);
		String lastname = eutil.getdatafromExcelFile("Sheet1",1, 1);
		String postalcode = eutil.getdatafromExcelFile("Sheet1", 2, 1);
		
		checkOutPage cp=new checkOutPage(driver);
		cp.getFirstnameTF().sendKeys(Firstname);
		cp.getLastnameTF().sendKeys(lastname);
		cp.getPostalTF().sendKeys(postalcode);
		cp.getContinue_button().click();
		cp.getFinish_button().click();
		
		String act_text= "Thank you for your order";
		WebElement exp_text = driver.findElement(By.xpath("//h2[text()=\"Thank you for your order!\"]"));
		String found_text=exp_text.getText();
		System.out.println(found_text);
		
		Assert.assertEquals(act_text, found_text);
		
	}
	
	
}
