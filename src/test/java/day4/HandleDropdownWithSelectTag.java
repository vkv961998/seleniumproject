package day4;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HandleDropdownWithSelectTag {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.navigate().to("https://www.opencart.com/index.php?route=account/register");
		WebElement drpCountryEle=driver.findElement(By.xpath("//select[@id='input-country']"));
		
		Select drpCountry=new Select(drpCountryEle);
		
		//selecting an option from the dropdown
		//drpCountry.selectByVisibleText("Australia");
		//drpCountry.selectByValue("56");
		//drpCountry.selectByIndex(53);
		
		
		//Find total options in dropdown
		List<WebElement> options=drpCountry.getOptions();
		/*for(int i=0;i<options.size();i++)
		{
			System.out.println(options.get(i).getText());
		}*/
		for(WebElement option:options)
		{
			System.out.println(option.getText());
		}
		System.out.println("Total number of elements in the dropdown: "+options.size());
		
		Thread.sleep(4000);
		driver.quit();
	}

}
