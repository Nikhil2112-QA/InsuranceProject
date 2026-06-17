package PageObject;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage extends BasePage {
	public HomePage(WebDriver driver) {
		super(driver);
		
	}

//Locators
@FindBy(xpath="//a[@class='btn btn-default']")	
WebElement registerbtn;

//Login Locators 
@FindBy(xpath="//input[@id='email']")
WebElement EnterEmail;
@FindBy(xpath="//input[@id='password']")
WebElement EnterPass;
@FindBy(xpath="//input[@name='submit']")
WebElement Clickloginbtn;
@FindBy(xpath="//h2[normalize-space()='Broker Insurance WebPage']")
WebElement brokerInsuranceText;
@FindBy(xpath="//input[@value='Log out']")
WebElement logoutbtn;



//Actions Methods
public void clickregisterbtn()
{
	registerbtn.click();
}

//Login Actions Method

public void EnterEmail(String email)
{
	EnterEmail.sendKeys(email);
}

public void EnterPassword(String pwd)
{
	EnterPass.sendKeys(pwd);
}

public void ClickLoginbutton()
{
	Clickloginbtn.click();
}

public String getBrokerInsuranceText()
{
    return brokerInsuranceText.getText();
}

public void ClickonLogoutbtn()
{
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    wait.until(ExpectedConditions.elementToBeClickable(logoutbtn))
        .click();
}

}
