package TestCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObject.HomePage;
import TestBase.BaseClass;

public class Tc_002_LoginTest extends BaseClass{
	
	@Test(groups= {"sanity",})
	public void LoginTest()
	{
		HomePage hp=new HomePage(driver);
				{
					
					logger.info("******Login Test Start******");
					hp.EnterEmail(p.getProperty("email"));
					hp.EnterPassword(p.getProperty("pass"));
					hp.ClickLoginbutton();
					logger.info("******Login done Successfully******");
					String actualText = hp.getBrokerInsuranceText();

					Assert.assertEquals(actualText, "Broker Insurance WebPage");

					logger.info("Broker Insurance WebPage text verified successfully");
						}
	}
}
