package day19;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
	public WebDriver driver;
	//Constructor
	LoginPage(WebDriver driver)
	{
		this.driver=driver;
	}
	//locators
	By img_logo_loc=By.xpath("//img[@alt='company-branding']");
	By txt_username_loc=By.name("username");
	By txt_password_loc=By.cssSelector("input[placeholder='Password']");
	By btn_submit_loc=By.xpath("//button[normalize-space()='Login']");
	//Actions
	public void setUsername(String username)
	{
		driver.findElement(txt_username_loc).sendKeys(username);
	}
	public void setPassword(String password)
	{
		driver.findElement(txt_password_loc).sendKeys(password);
	}
	public void clickSubmit()
	{
		driver.findElement(btn_submit_loc).click();
	}
	public boolean checkLogoPresence()
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		WebElement logo=wait.until(ExpectedConditions.visibilityOf(driver.findElement(img_logo_loc)));
		boolean status=logo.isDisplayed();
		return status;
	}
}
