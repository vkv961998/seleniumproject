

package day6;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleBrowserWindows {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();

		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.xpath("//a[text()='OrangeHRM, Inc']")).click();

		//Approach1
		Set<String> windowids=driver.getWindowHandles();
		List<String> windowidsList=new ArrayList<>(windowids);
		
		String parentWindowID=windowidsList.get(0);
		String childWindowID=windowidsList.get(1);
		
		driver.switchTo().window(childWindowID);
		driver.findElement(By.xpath("//input[@id='Form_getForm_Email']")).sendKeys("ABC");
		
		driver.switchTo().window(parentWindowID);
		driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("ABC");
		
		//Approach2
//		Set<String> windowids=driver.getWindowHandles();
		//switching
		/*for(String winid:windowids)
		{
			String title=driver.switchTo().window(winid).getTitle();
			if(title.equals("OrangeHRM HR Software | Free & Open Source HR Software | HRMS | HRIS | OrangeHRM"))
			{
				driver.findElement(By.xpath("//input[@id='Form_getForm_Email']")).sendKeys("ABC");

			}
		}*/
		
		//closing specific browser windows based on our choice
		Thread.sleep(4000);
		for(String winid:windowids)
		{
			String title=driver.switchTo().window(winid).getTitle();
			if(title.contains("OrangeHRM HR Software | Free & Open Source HR Software"))
			{
				driver.close();

			}
		}
	}

}
