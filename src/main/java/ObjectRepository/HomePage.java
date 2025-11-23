package ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
	WebDriver driver;
	public HomePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements( driver,this);
		
	}
	@FindBy(linkText = "Facebook")
	private WebElement FacebookButton;
	
	public WebElement getFacebookButton() {
		return FacebookButton;
	}
	@FindBy(id = "add-to-cart-sauce-labs-backpack")
	private WebElement addToCart;
	
	@FindBy(id = "shopping_cart_container")
	private WebElement store;
	
	@FindAll({@FindBy(linkText = "About"),@FindBy(id = "about_sidebar_link")})
	 private WebElement about_button;
	
	public WebElement getAbout_button() {
		return about_button;
	}

	public WebElement getStore() {
		return store;
	}

	//autohealing
	@FindAll({@FindBy(id = "react-burger-menu-btn"),@FindBy(xpath = "//button[text()=\"Open Menu\"]")})
	private WebElement openMenu;
	
	@FindBy(id = "logout_sidebar_link")
	WebElement logout;
	
	 
	public WebElement getLogout() {
		return logout;
	}

	public WebElement getOpenMenu() {
		return openMenu;
	}

	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getAddToCart() {
		return addToCart;
	}

}
