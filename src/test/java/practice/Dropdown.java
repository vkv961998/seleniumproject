package practice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Dropdown {
	public static void main(String args[])
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.cit.com/cit-bank/resources/calculators/certificate-of-deposit-calculator");
		driver.manage().window().maximize();
		//String file=System.getProperty("user.dir")+"\\testdata\\caldata2.xlsx";
		String element="Compounded Annually";

		WebElement dropdown=driver.findElement(By.xpath("//div[@class='mat-form-field-infix ng-tns-c102-3']"));
		
		WebElement compounding=driver.findElement(By.xpath("//div[@class='mat-form-field-infix ng-tns-c102-3']"));
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", dropdown);
		List<WebElement> dropdownele=driver.findElements(By.xpath("//span[@class='mat-option-text']"));

		System.out.println(dropdownele.size());
		for(int i=0;i<dropdownele.size();i++)
		{
			String text=dropdownele.get(i).getText();
			if(text.equals(compounding))
			{
				js.executeScript("arugments[0].click();", dropdownele.get(i));
			}
		}
	}
}
