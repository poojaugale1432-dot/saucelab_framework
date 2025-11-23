package Helper_Attribute;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class enabled {
	@Test(enabled = false)
	public void Myntra() {
		Reporter.log("Myntra executed",true);
	}
	
	@Test 
	public void Amazon() {
		Reporter.log("Amazon executed",true);
	}
	
	@Test(enabled = true)
	public void Flipkart() {
		Reporter.log("Flipkart executed",true);
	}

}
