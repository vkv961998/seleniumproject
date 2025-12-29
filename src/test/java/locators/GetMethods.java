package locators;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetMethods {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		Thread.sleep(30000);
		System.out.println("Title of the page: "+driver.getTitle());
		System.out.println("URL of the page: "+driver.getCurrentUrl());
		/*System.out.println("Page source............");
		System.out.println(driver.getPageSource());*/
		System.out.println(driver.getWindowHandle());
		driver.findElement(By.xpath("//a[text()='OrangeHRM, Inc']")).click();
		Thread.sleep(8000);
		Set<String> windowids=driver.getWindowHandles();
		for(String winid:windowids)
		{
			System.out.println(winid);
		}
		driver.quit();
	}

}
