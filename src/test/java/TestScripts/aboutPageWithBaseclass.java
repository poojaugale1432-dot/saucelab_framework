package TestScripts;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import BaseClassUtility.BaseClass;
import ObjectRepository.HomePage;

public class aboutPageWithBaseclass extends BaseClass {
	@Test(groups = {"smoke","regression"})
	public void aboutpageTest() throws InterruptedException, IOException {
		Thread.sleep(3000);
		HomePage hp = new HomePage(driver);
		hp.getOpenMenu().click();
		Thread.sleep(2000);
		hp.getAbout_button().click();
		
		TakesScreenshot ts = (TakesScreenshot)driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File per = new File("./Errorshot/kkkk.png");
		FileHandler.copy(temp, per);
		
		  String act_text= "Build apps users love with AI-driven qual";   
		WebElement exp_text = driver.findElement(By.xpath("//h1[text()=\"Build apps users love with AI-driven quality\"]"));
		String found_text = exp_text.getText();
		System.out.println(found_text);
		
		SoftAssert soft = new SoftAssert();
		soft.assertEquals(act_text, found_text);
		driver.navigate().back();
		soft.assertAll();
	}

}
