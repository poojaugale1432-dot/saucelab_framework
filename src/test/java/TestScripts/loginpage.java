package TestScripts;
 
import java.io.IOException;
import java.time.Duration;
  
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import ObjectRepository.loginPage;
import Utilities.PropertyFileUtility;

public class loginpage {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		 
		PropertyFileUtility putil = new PropertyFileUtility();
		String URL = putil.getDataFromPropertyFile("url");
		String User = putil.getDataFromPropertyFile("username");
		String Pass = putil.getDataFromPropertyFile("password");
		
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get(URL);
		
		loginPage lp=new loginPage(driver);
		lp.getUsernameTF().sendKeys(User);
		lp.getPasswordTF().sendKeys(Pass);
		lp.getLoginButton().click();
		
		       
		   
 	}

 
	 

}
