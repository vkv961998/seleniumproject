package day4;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assignment {
	public static void main(String args[]) throws InterruptedException
	{
		WebDriver driver=new ChromeDriver();
		driver.navigate().to("https://phppot.com/demo/jquery-dependent-dropdown-list-countries-and-states/");
		//driver.get("https://phppot.com/demo/jquery-dependent-dropdown-list-countries-and-states/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		/*List<WebElement> countries=driver.findElements(By.xpath("//select[@name='country']//option"));
		for(WebElement options:country)
		{
			System.out.println(options.getText());
		}

		for(WebElement options:country)
		{
			if(options.getText().equals("Brazil"))
			{
				options.click();
			}

		}
		Thread.sleep(2000);
		List<WebElement> state=driver.findElements((By.xpath("//select[@name='state']//option")));
		for(WebElement options:state)
		{
			if(options.getText().equals("Ceara"))
			{
				options.click();
				break;
			}
		}*/
		WebElement countrydrp=driver.findElement(By.xpath("//select[@name='country']"));
		Select country=new Select(countrydrp);
		country.selectByIndex(4);
		WebElement statedrp=driver.findElement(By.xpath("//select[@name='state']"));
		Select state=new Select(statedrp);
		state.selectByValue("23");
		//state.selectByIndex(23);
		driver.navigate().back();
		Thread.sleep(3000);
		driver.navigate().forward();
		driver.navigate().refresh();
		Thread.sleep(4000);	
	}
}
