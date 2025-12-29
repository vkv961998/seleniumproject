package day8;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assignment2 {
	static void driverFunc(WebDriver driver, String URL)
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();

		driver.navigate().to(URL);
	}
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		
		/*driverFunc(driver,"https://www.dummyticket.com/dummy-ticket-for.visa-application/")
		driver.findElement(By.xpath("//input[@id='product_551' and @type='radio']")).click();;

		driver.findElement(By.xpath("//input[@id='departon']")).click();
		Select month=new Select(driver.findElement(By.xpath("//select[@aria-label='Select month']")));
		Select year=new Select(driver.findElement(By.xpath("//select[@aria-label='Select year']")));
		String date="13";
		month.selectByVisibleText("Jan");
		year.selectByVisibleText("2024");


		List<WebElement> dates=driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//td"));
		for(WebElement item:dates)
		{
			if(item.getText().equals(date))
			{
				item.click();
				break;
			}
		}

		if(driver.findElement(By.xpath("//tr[@class='order-total']//span[@class='woocommerce-Price-amount amount']")).getText().equals("1,450"))
		{
			System.out.println("Text is same");
		}
		else
		{
			System.out.println("Text is different");
		}
		*/
		driverFunc(driver,"https://jqueryui.com/datepicker/");
		driver.switchTo().frame(0);
		String year="2024",month="March",date="14";
		driver.findElement(By.xpath("//input[@id='datepicker']")).click();
		
		while(true)
		{
			String mon=driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
			String yr=driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
			if(year.equals(yr) && month.equals(mon))
			{
				break;
			}
			driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();
		}
		List<WebElement> dates=driver.findElements(By.xpath("//tbody//td"));
		for(WebElement item:dates)
		{
			if(item.getText().equals(date))
			{
				item.click();
				break;
			}
		}
	}

}
