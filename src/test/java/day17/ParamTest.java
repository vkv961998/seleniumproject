package day17;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

public class ParamTest {
	WebDriver driver;
	@BeforeClass
	@Parameters({"browser","url"})
	void setup(String br, String appurl) throws InterruptedException
	{	
		if(br.equalsIgnoreCase("chrome"))
		{
			driver=new ChromeDriver();
		}
		else if(br.equalsIgnoreCase("edge"))
		{
			driver=new EdgeDriver();
		}
		else
		{
			driver=new FirefoxDriver();
		}
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get(appurl);
		driver.manage().window().maximize();
		Thread.sleep(5000);
	}
	@Test(priority=1)
	void testLogo() throws InterruptedException 
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(16));		
		try 
		{
			WebElement logo=wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//img[@alt='company-branding']"))));
			boolean status=logo.isDisplayed();
			Assert.assertEquals(status, true);
		}
		catch(Exception e)
		{
			Assert.fail();
		}
	}
	@Test(priority=2)
	void testHomePageTitle()
	{
		Assert.assertEquals(driver.getTitle(),"OrangeHRM","titles are not matching");
	}
	@AfterClass
	void closeApp()
	{
		driver.quit();
	}
}
