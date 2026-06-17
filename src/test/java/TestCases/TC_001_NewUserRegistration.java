package TestCases;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import PageObject.HomePage;
import PageObject.RegisterPage;
import TestBase.BaseClass;

public class TC_001_NewUserRegistration extends BaseClass 
{

	@Test(priority=1 ,groups={"regression","Master"})
	public void RegistraionPage()
	{
		logger.info("******Starting Test Case****** ");
		try {
		HomePage hp=new HomePage(driver);
		hp.clickregisterbtn();
		logger.info("******Click on Register button****** ");
		
		RegisterPage rp=new RegisterPage(driver);
		
		rp.selectTitle();
		logger.info("******Select Suitable Title****** ");
		rp.setFirstNmae("Nikhil");
		rp.setSurtName("Pawar");
		rp.setPhoneNumber("76489276");
		rp.setYear();
		rp.setMonth();
		rp.setBirthDate();
		rp.checkBoxes();
		rp.LicencePeriod();
		rp.selectOccupation();
		rp.Address("Mumbai");
		rp.enterCity("Mumbai");
		rp.enterCountry("India");
		rp.postCode("2000");
		rp.enterEmail("mno@gmail.com");
		rp.pass("123");
	    rp.coPass("123");
	    rp.clickCreatebtn();	
	    logger.info("******Click on New create user****** ");
		}
		catch(Exception e)
		{
			logger.error("*****Test Failed******");
			Assert.fail(); 
		}
	}

	@Test(priority=2,groups= {"sanity","Master"})
	public void VerifyTitle() {
		logger.info("******Verify Title ****** ");
		Assert.assertEquals(driver.getTitle(), "Insurance Broker System - Login");
	}
	@Test(priority=3,groups= {"regression"})
	public void getcurrentURL()
	{ 
		logger.info("******Verify Url****** ");
		String actualUrl = driver.getCurrentUrl();
		String expectedUrl = "https://demo.guru99.com/insurance/v1/index.php";

		Assert.assertEquals(actualUrl, expectedUrl);
	}


}
