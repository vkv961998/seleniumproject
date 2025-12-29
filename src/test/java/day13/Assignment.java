package day13;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment {

	public static void main(String[] args) throws IOException {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.cit.com/cit-bank/resources/calculators/certificate-of-deposit-calculator");
		driver.manage().window().maximize();
		String file=System.getProperty("user.dir")+"\\testdata\\caldata2.xlsx";
		List<WebElement> dropdownele=driver.findElements(By.xpath("//span[@class='mat-option-text']"));
		int rows=ExcelUtils.getRowCount(file, "Sheet1");
		for(int i=1;i<=rows;i++)
		{
			String initialdeposit=ExcelUtils.getCellData(file, "Sheet1", i, 0);
			String interestrate=ExcelUtils.getCellData(file, "Sheet1", i, 1);
			String length=ExcelUtils.getCellData(file, "Sheet1", i, 2);
			String compounding=ExcelUtils.getCellData(file, "Sheet1", i, 3);
			String exptotal=ExcelUtils.getCellData(file, "Sheet1", i, 4);
			
			driver.findElement(By.xpath("//input[@id='mat-input-0']")).clear();
			driver.findElement(By.xpath("//input[@id='mat-input-0']")).sendKeys(initialdeposit);
			driver.findElement(By.xpath("//input[@id='mat-input-1']")).clear();
			driver.findElement(By.xpath("//input[@id='mat-input-1']")).sendKeys(length);
			driver.findElement(By.xpath("//input[@id='mat-input-2']")).clear();
			driver.findElement(By.xpath("//input[@id='mat-input-2']")).sendKeys(interestrate);
			
			WebElement dropdown=driver.findElement(By.xpath("//div[@class='mat-form-field-infix ng-tns-c102-3']"));
			JavascriptExecutor js=(JavascriptExecutor) driver;
			js.executeScript("arguments[0].click();", dropdown);
			
			for(WebElement ele:dropdownele)
			{
				String text=ele.getText();
				if(text.equals(compounding))
				{
					js.executeScript("arugments[0].click();", ele);
				}
			}
			driver.findElement(By.xpath("//button[@id='CIT-chart-submit']//div[@class='mdc-button__ripple']")).click();
		}
	}

}
