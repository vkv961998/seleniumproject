package day1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class OrangeHRMLoginTest {

	public static void main(String[] args) throws InterruptedException {
		//WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		
		/*Thread.sleep(30000);
		driver.findElement(By.name("username")).sendKeys("Admin");
		//Thread.sleep(5000);

		driver.findElement(By.name("password")).sendKeys("admin123");
		//Thread.sleep(10000);

		driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button")).click();
		Thread.sleep(5000);
		String act_title=driver.getTitle();
		String exp_title="OrangeHRM";
		Thread.sleep(5000);

		
		String act_label=driver.findElement(By.xpath("//*[@id='app']/div[1]/div[1]/header/div[1]/div[1]/span/h6")).getText();
		String exp_label="Dashboard12";
		if(act_label.equals(exp_label))
		{
			System.out.println("Test passed");
		}
		else
		{
			System.out.println("Test failed");
		}
		driver.quit();*/
	}

}
