package practice;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandles {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();

		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.xpath("//a[contains(text(), 'OrangeHRM')]")).click();
		Set<String> windowhandles=driver.getWindowHandles();
		
		//Approach1
		/*List<String> windowidsList=new ArrayList<String>(windowhandles);
		String parentwindow=windowidsList.get(0);
		String childwindow=windowidsList.get(1);
		driver.switchTo().window(childwindow);
		driver.findElement(By.xpath("//div[contains(@class,'d-flex web')]//button[contains(text(),'Book a ')]")).click();
		String title="Sign Up for a Free HR Software Demo | OrangeHRM | OrangeHRM";
		if(driver.getTitle().equals(title))
		{
			System.out.println("Assertion is completed");
		}
		else
		{
			System.out.println("Assertion is not completed");
		}*/
		
		//Approach2
		for(String wh:windowhandles)
		{
			String title=driver.switchTo().window(wh).getTitle();
			if(title.contains(" | HRMS | HRIS | OrangeHRM"))
			{
				driver.findElement(By.xpath("//div[contains(@class,'d-flex web')]//button[contains(text(),'Book a ')]")).click();
				String newtitle="Sign Up for a Free HR Software Demo | OrangeHRM | OrangeHRM";
				if(driver.getTitle().equals(newtitle))
				{
					System.out.println("Assertion is completed");
				}
				else
				{
					System.out.println("Assertion is not completed");
				}
			}
		}
		
	}

}
