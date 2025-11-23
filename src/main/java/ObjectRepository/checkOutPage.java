package ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class checkOutPage {
	
	WebDriver driver;
	
	public checkOutPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements( driver,this);
	}
	
	@FindBy(id = "first-name")
	private WebElement firstnameTF;
	
	@FindBy(id = "last-name")
	private WebElement lastnameTF;
	
	@FindBy(id = "postal-code")
	private WebElement postalTF;
	
	@FindBy(id = "continue")
	private WebElement continue_button;
	
	@FindBy(id = "finish")
	private WebElement finish_button;
	
	public WebElement getFinish_button() {
		return finish_button;
	}

	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getFirstnameTF() {
		return firstnameTF;
	}

	public WebElement getLastnameTF() {
		return lastnameTF;
	}

	public WebElement getPostalTF() {
		return postalTF;
	}

	public WebElement getContinue_button() {
		return continue_button;
	}

}
