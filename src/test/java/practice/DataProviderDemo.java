package practice;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class DataProviderDemo {
	WebDriver driver;
	@BeforeClass
	void setup()
	{
		driver=new ChromeDriver();
	}
	@Test(dataProvider="dp")
	void testLogin(String email,String pwd) throws InterruptedException
	{
		driver.get("https://demo.nopcommerce.com/login?returnUrl=%2F");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@id='Email']")).sendKeys(email);
		driver.findElement(By.xpath("//input[@id='Password']")).sendKeys(pwd);
		driver.findElement(By.xpath("//button[normalize-space()='Log in']")).click();
		Thread.sleep(3000);
		String exptitle="nopCommerce demo store";
		String acttitle=driver.getTitle();
		Assert.assertEquals(exptitle, acttitle,"Titles dont match");
	}
	@AfterTest
	void tearDown()
	{
		driver.close();
	}
	@DataProvider(name="dp",indices= {0,1,3})
	String[][] logindata()
	{
		String a[][]= {{"abc123@gmail.com","test123"},
						{"sdfkl@gmail.com","sdlf"},
						{"keerti@gmail.com","kullu12345"},
						{"abc123@gmail.com","test123"},
						{"abc123@gmail.com","sdfj"}};
		return a;
	}

}
