package TestCases;

import org.testng.annotations.Test;

import PageObject.HomePage;
import TestBase.BaseClass;

public class Tc_003_logout extends BaseClass {
	@Test(groups= {"regression",""})
	public void Logout_Validation() {
		HomePage hp=new HomePage(driver);
		logger.info("*****Test Start******");
		hp.EnterEmail("fgh@gmail.com");
		hp.EnterPassword("123");
		hp.ClickLoginbutton();
		logger.info("******Login done Successfully******");
		
		hp.ClickonLogoutbtn();
		logger.info("******Test Pass Successfully******");
	}

}
