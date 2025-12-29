package day16;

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
		Thread.sleep(2000);
		String exp_title="nopCommerce demo store";
		String act_title=driver.getTitle();
		Assert.assertEquals(exp_title, act_title);
	}
	@AfterTest
	void tearDown()
	{
		driver.close();
	}
	@DataProvider(name="dp",indices= {1,2,4})
	String[][] loginData()
	{
		String data[][]= {{ "abc@gmail.com", "test123" }, 
				{ "keertivardhanvadrevu@gmail.com", "kullu12345" },
				{ "pavanoltraining@gmail.com", "test3" },
				{ "keertivardhanvadrevu@gmail.com", "kullu12345" },
				{ "pavanoltraining@gmail.com", "test@123" } 
		};
		return data;
	}
}
