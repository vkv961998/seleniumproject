package day19;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class LoginTest {
	WebDriver driver;
	//LoginPage lp;
	LoginPage2 lp;
	@BeforeClass
	void setup()
	{
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}
	@Test(priority=1)
	void testLogo()
	{
		lp=new LoginPage2(driver);		
		Assert.assertEquals(lp.checkLogoPresence(), true);
	}
	@Test(priority=2)
	void testLogin()
	{
		lp.setUsername("Admin");
		lp.setPassword("admin123");
		lp.clickSubmit();
		Assert.assertEquals(driver.getTitle(), "OrangeHRM");
	}
	@AfterClass
	void tearDown()
	{
		driver.close();
	}
}
