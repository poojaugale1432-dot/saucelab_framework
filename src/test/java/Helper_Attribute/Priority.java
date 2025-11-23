package Helper_Attribute;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Priority {
	
	@Test(priority = -4)
	public void Myntra() {
		Reporter.log("Myntra executed",true);
	}
	
	@Test(priority = 2)
	public void Amazon() {
		Reporter.log("Amazon executed",true);
	}
	
	@Test(priority = -1)
	public void Flipkart() {
		Reporter.log("Flipkart executed",true);
	}
	
	@Test(priority = -3)
	public void Meesho() {
		Reporter.log("Messho executed",true);
	}
	
	@Test
	public void Bigbasket() {
		Reporter.log("Bigbasket executed",true);
	}	
	@Test(priority = -10)
	public void Swiggy() {
		Reporter.log("Swiggy executed",true);
	}
}
