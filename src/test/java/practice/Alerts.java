package practice;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.Window;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Alerts {
	static void driverFunc(WebDriver driver, String URL)
	{
		driver.manage().window().maximize();;
		
		driver.navigate().to(URL);
	}

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driverFunc(driver, "https://the-internet.herokuapp.com/javascript_alerts");
		/*driver.findElement(By.xpath("//button[normalize-space()='Click for JS Prompt']")).click();
		Alert a=driver.switchTo().alert();
		a.sendKeys("hi");
		a.accept();
		String exptext=driver.findElement(By.xpath("//p[@id='result']")).getText();
		String actualtext="You entered: hi";
		if(exptext.equals(actualtext))
		{
			System.out.println("Test case has passed");
		}
		else
		{
			System.out.println("Test case has failed");
		}*/
		/*driverFunc(driver,"https://the-internet.herokuapp.com/javascript_alerts");
		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Alert']")).click();
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		Alert alert=wait.until(ExpectedConditions.alertIsPresent());
		String text=alert.getText();
		System.out.println(text);
		alert.accept();*/
		driver.get("https://admin:admin@the-internet.herokuapp.com/basic_auth");
		String text=driver.findElement(By.xpath("//p[contains(text(),'Congratulations!')]")).getText();
		
		if(text.contains("Congratulations"))
		{
			System.out.println("Test has passed");
		}
		else
		{
			System.out.println("Test has failed");
		}
	}

}
