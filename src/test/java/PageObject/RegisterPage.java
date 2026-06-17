package PageObject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RegisterPage extends BasePage {

	public RegisterPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
//Locators
@FindBy(xpath="//select[@id='user_title']")
WebElement TitleDrpdwn;
@FindBy(xpath="//input[@id='user_firstname']")
WebElement TxtfirstName;
@FindBy(xpath="//input[@id='user_surname']")
WebElement txtsurname;
@FindBy(xpath="//input[@id='user_phone']")
WebElement txtphoneno;
@FindBy(xpath="//select[@id='user_dateofbirth_1i']")
WebElement selectYear;
@FindBy(xpath="//select[@id='user_dateofbirth_2i']")
WebElement selectMonth;
@FindBy(xpath="//select[@id='user_dateofbirth_3i']")
WebElement selectBirthdate;
@FindBy(xpath="//input[@id='licencetype_t']")
WebElement checkBox;
@FindBy(xpath="//select[@name='licenceperiod']")   ////select[@id='user_licenceperiod']  /select[@name='licenceperiod']")
WebElement licencedrp;
@FindBy(xpath="//select[@id='user_occupation_id']")
WebElement Occupationdrp;
@FindBy(xpath="//input[@id='user_address_attributes_street']")
WebElement txtAddress;
@FindBy(xpath="//input[@id='user_address_attributes_city']")
WebElement txtCity;
@FindBy(xpath="//input[@id='user_address_attributes_county']")
WebElement txtcountry;
@FindBy(xpath="//input[@id='user_address_attributes_postcode']")
WebElement postcode;
@FindBy(xpath="//input[@id='user_user_detail_attributes_email']")
WebElement txtEmail;
@FindBy(xpath="//input[@id='user_user_detail_attributes_password']")
WebElement txtpass;
@FindBy(xpath="//input[@id='user_user_detail_attributes_password_confirmation']")
WebElement confirmpass;
@FindBy(xpath="//input[@name='submit']")
WebElement createbtn;



//Actions Method

public void selectTitle() {
	Select drop=new Select(TitleDrpdwn);
	drop.selectByIndex(0);;
}

public void setFirstNmae(String FirstName)
{
	TxtfirstName.sendKeys(FirstName);
}

public void setSurtName(String SurName)
{
	txtsurname.sendKeys(SurName);
}

public void setPhoneNumber(String phone)
{
	txtphoneno.sendKeys(phone);
}
public void setYear()
{
	Select s =new Select(selectYear);
	s.selectByContainsVisibleText("1990");
}

public void setMonth() {
	 Select s=new Select(selectMonth);
	 s.selectByValue("12");
}

public void setBirthDate()
{
Select s1=new Select(selectBirthdate);
s1.selectByVisibleText("2");
}

public void checkBoxes()
{
	checkBox.click();
}

public void LicencePeriod()
{
	Select s=new Select(licencedrp);
	s.selectByContainsVisibleText("6");
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	wait.until(ExpectedConditions.visibilityOfElementLocated(
	    By.id("user_licenceperiod")));
}

public void selectOccupation()
{
	Select s=new Select(Occupationdrp);
	s.selectByIndex(0);
}

public void Address(String Address)
{
	txtAddress.sendKeys(Address);
}

public void enterCity(String City)
{
	txtCity.sendKeys(City);
}

public void enterCountry(String Country)
{
	txtcountry.sendKeys(Country);
}
public void postCode(String Post)
{
	postcode.sendKeys(Post);
}

public void enterEmail(String Email)
{
	txtEmail.sendKeys(Email);
}


public void pass(String Password)
{
	txtpass.sendKeys(Password);
}
public void coPass(String confirm)
{
	confirmpass.sendKeys(confirm);
}

public void clickCreatebtn()
{
	createbtn.click();	
}



}