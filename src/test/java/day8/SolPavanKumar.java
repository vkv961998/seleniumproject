package day8;

import java.time.Duration;
import java.util.Arrays;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SolPavanKumar {
	public static void main(String args[])
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://blazedemo.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.xpath("//select[@name='fromPort']")).sendKeys("Mexico City");
		driver.findElement(By.xpath("//select[@name='toPort']")).sendKeys("Berlin");
		driver.findElement(By.xpath("//input[@value='Find Flights']")).click();

		int rows=driver.findElements(By.xpath("//table[@class='table']//tbody//tr")).size();

		String pricesArr[]=new String[rows];
		for(int r=1;r<=rows;r++)
		{
			String price=driver.findElement(By.xpath("//table[@class='table']//tbody//tr["+r+"]//td[6]")).getText();
			pricesArr[r-1]=price;
		}

		Arrays.sort(pricesArr);
		String lowestPrice=pricesArr[0];

		for(int r=1;r<=rows;r++)
		{
			String price=driver.findElement(By.xpath("//table[@class='table']//tbody//tr["+r+"]//td[6]")).getText();
			if(price.equals(lowestPrice))
			{
				driver.findElement(By.xpath("//table[@class='table']//tr["+r+"]/td[1]")).click();
				break;
			}
		}
		driver.findElement(By.xpath("//input[@value='Purchase Flight']")).click();

		//10 - validation
		String msg=driver.findElement(By.xpath("//h1")).getText();

		if(msg.contains("Thank you for your purchase"))
		{
			System.out.println("Success !! Passed");
		}
		else
		{
			System.out.println("Failed");	
		}

		driver.quit();
	}
}
