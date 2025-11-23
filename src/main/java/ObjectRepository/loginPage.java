package ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class loginPage {
	
	WebDriver driver;
	public loginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements( driver,this);
		
	}
	
	@FindBy(id = "user-name")
	private WebElement usernameTF;
	
	@FindBy(id = "password")
	private WebElement passwordTF;
	
	@FindBy(id = "login-button")
	private WebElement loginButton;
	
	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getUsernameTF() {
		return usernameTF;
	}

	public WebElement getPasswordTF() {
		return passwordTF;
	}

	public WebElement getLoginButton() {
		return loginButton;
	}
	
	public void LogInAction(String user,String pass) {
		usernameTF.sendKeys(user);
		passwordTF.sendKeys(pass);
		loginButton.click();
	}
	

}
