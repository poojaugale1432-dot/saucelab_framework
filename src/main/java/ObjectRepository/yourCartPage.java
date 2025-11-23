package ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class yourCartPage {
	
	WebDriver driver;
	
	public yourCartPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements( driver,this);
	}
	
	@FindBy(id = "checkout")
	private WebElement checkout_button;

	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getCheckout_button() {
		return checkout_button;
	}

}
