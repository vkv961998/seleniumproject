package practice;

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
		driver.manage().window().maximize();
		WebElement drpCountry=driver.findElement(By.xpath("//select[@id='input-country']"));
		Select dropdown=new Select(drpCountry);
		//dropdown.selectByIndex(34);
		//dropdown.selectByValue("25");
		dropdown.selectByVisibleText("Bhutan");
		
		driver.manage().window().minimize();;
		Thread.sleep(2000);
		List<WebElement> options=dropdown.getOptions();
		for(WebElement option:options)
		{
			System.out.println(option.getText());
		}
		driver.close();
	}

}
