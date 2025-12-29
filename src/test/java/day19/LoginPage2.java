package day19;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage2 {
	public WebDriver driver;
	//Constructor
	LoginPage2(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	//WebElements Locators+Identification
	//@FindBy(xpath="//img[@alt='company-branding']")
	@FindBy(how=How.XPATH,using="//img[@alt='company-branding']")
	WebElement img_logo;
	
	@FindBy(name="username")
	WebElement txt_username;
	
	@FindBy(css="input[placeholder='Password']")
	WebElement txt_password;
	
	@FindBy(xpath="//button[normalize-space()='Login']")
	WebElement btn_submit;
	
	/*@FindBy(tagName="a")
	List<WebElement> links;*/
	//Actions
	public void setUsername(String username)
	{
		txt_username.sendKeys(username);
	}
	public void setPassword(String password)
	{
		txt_password.sendKeys(password);
	}
	public void clickSubmit()
	{
		btn_submit.click();
	}
	public boolean checkLogoPresence()
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		WebElement logo=wait.until(ExpectedConditions.visibilityOf(img_logo));
		boolean status=logo.isDisplayed();
		return status;
	}
}
