package practice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutoSuggestDropdown {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://google.com");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.xpath("//input[@title='Search']")).sendKeys("selenium");
		List<WebElement> options=driver.findElements(By.xpath("//div[@role='option']//span[contains(text(), 'selenium')]"));
		for(WebElement option:options)
		{
			if(option.getText().equals("selenium testing"))
			{
				option.click();
			}
		}
	}

}
