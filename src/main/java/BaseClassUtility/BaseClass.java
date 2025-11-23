package BaseClassUtility;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;



import ObjectRepository.HomePage;
import ObjectRepository.loginPage;
import Utilities.PropertyFileUtility;

public class BaseClass {
	public WebDriver driver;
	@BeforeSuite (groups = {"smoke","regression"})
	public void configBS(){
		Reporter.log("database connected",true);
	}
	
	@BeforeTest  (groups = {"smoke","regression"})
	public void configBT() {
		Reporter.log("Pre-conditions if any",true);
	}
	
	@Parameters("Browser")
	@BeforeClass  (groups = {"smoke","regression"})
	public void configBC(/*String brow*/) throws IOException {
		PropertyFileUtility putil = new PropertyFileUtility();
		String URL = putil.getDataFromPropertyFile("url");
		
		//String BROWSER = brow;
		
		/*if(BROWSER.equalsIgnoreCase("Chrome")) {
			driver = new ChromeDriver();
		}
		else if(BROWSER.equalsIgnoreCase("Edge")) {
			driver = new EdgeDriver();
		}
		else if(BROWSER.equalsIgnoreCase("Firefox")) {
			driver = new FirefoxDriver();
		}
		else {
		driver=new ChromeDriver();
		}*/
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get(URL);
		Reporter.log("browser launched successfully",true);
	}
	
	@BeforeMethod  (groups = {"smoke","regression"})
	public void configBM() throws IOException {
		PropertyFileUtility putil = new PropertyFileUtility();
		String User = putil.getDataFromPropertyFile("username");
		String Pass = putil.getDataFromPropertyFile("password");
		loginPage lp=new loginPage(driver);
		lp.getUsernameTF().sendKeys(User);
		lp.getPasswordTF().sendKeys(Pass);
		lp.getLoginButton().click();
		Reporter.log("logged in successfully",true);
	}
	
	@AfterMethod  (groups = {"smoke","regression"})
	public void configAM() {
		HomePage hp = new HomePage(driver);
		hp.getOpenMenu().click();
		hp.getLogout().click();
		Reporter.log("logged out successfully",true);
	}
	
	@AfterClass  (groups = {"smoke","regression"})
	public void configAC() {
		driver.close();
		Reporter.log("browser closed",true);
	}
	
	@AfterTest  (groups = {"smoke","regression"})
	public void configAT() {
		Reporter.log("post condition if any",true);
	}
	
	@AfterSuite  (groups = {"smoke","regression"})
	public void configAS() {
		Reporter.log("database disconnected",true);
	}

}
