package practice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleDropdownWithoutSelectTag {
	public static void main(String args[])
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.navigate().to("https://www.jquery-az.com/boots/demo.php?ex=63.0_2");

		driver.findElement(By.xpath("//span[@class='multiselect-selected-text']")).click();
		List<WebElement> options=driver.findElements(By.xpath("//ul[contains(@class,'multiselect')]//input"));
		for(WebElement option:options)
		{
			System.out.println(option.getAttribute("value"));
		}
		driver.manage().window().minimize();
		for(int i=0;i<options.size();i++)
		{
			String text=options.get(i).getAttribute("value");;
			if(text.equals("csharp")||text.equals("MSSQL"))
			{
				options.get(i).click();
			}
		}
		driver.manage().window().maximize();
	}
}
