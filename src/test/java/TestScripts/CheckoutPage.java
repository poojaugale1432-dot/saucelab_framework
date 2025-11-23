package TestScripts;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
 
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import ObjectRepository.HomePage;
import ObjectRepository.checkOutPage;
import ObjectRepository.loginPage;
import ObjectRepository.yourCartPage;

public class CheckoutPage {

	public static void main(String[] args) throws IOException, InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		
		FileInputStream fis2 = new FileInputStream("C:\\Users\\lenovo\\Desktop\\swags.xlsx");
		Workbook wb = WorkbookFactory.create(fis2);
		String Firstname = wb.getSheet("Sheet1").getRow(0).getCell(1).getStringCellValue();
		String lastname = wb.getSheet("Sheet1").getRow(1).getCell(1).getStringCellValue();
		String postalcode = wb.getSheet("Sheet1").getRow(2).getCell(1).getStringCellValue();
		wb.close();
		
		 
		FileInputStream fil = new FileInputStream("C:\\Users\\lenovo\\Desktop\\saucedemo.properties");
		Properties prop = new Properties();
		prop.load(fil);
		String URL = prop.getProperty("url");
		String User = prop.getProperty("username");
		String Pass = prop.getProperty("password");
		
		driver.get(URL);
		loginPage lp=new loginPage(driver);
		lp.LogInAction(User, Pass);
		
		HomePage hp = new HomePage(driver);
		hp.getStore().click();
		Thread.sleep(2000);
		yourCartPage yp = new yourCartPage(driver);
		yp.getCheckout_button().click();
		
		checkOutPage cp=new checkOutPage(driver);
		cp.getFirstnameTF().sendKeys(Firstname);
		cp.getLastnameTF().sendKeys(lastname);
		cp.getPostalTF().sendKeys(postalcode);
		cp.getContinue_button().click();
		

	}

}
