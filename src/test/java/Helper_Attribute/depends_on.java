package Helper_Attribute;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class depends_on {
	
	@Test(enabled = true)
	public void createAccount() {
		Reporter.log("create account",true);
	}
	
	@Test  
	public void editAccount() {
		Reporter.log("edit account",true);
	}
	
	@Test(dependsOnMethods = "createAccount")
	public void deleteAccount() {
		Reporter.log("delete account",true);
		
	}

}
