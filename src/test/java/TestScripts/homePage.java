package TestScripts;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import ObjectRepository.HomePage;
import ObjectRepository.loginPage;

public class homePage {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		FileInputStream fil = new FileInputStream("C:\\Users\\lenovo\\Desktop\\saucedemo.properties");
		Properties prop = new Properties();
		prop.load(fil);
		String URL = prop.getProperty("url");
		String User = prop.getProperty("username");
		String Pass = prop.getProperty("password");
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get(URL);
		
		loginPage lp=new loginPage(driver);
		 lp.LogInAction(User, Pass);
		
		HomePage hp = new HomePage(driver);
		hp.getAddToCart().click();
		hp.getStore().click();
		       
		   
 	}

	}

 
