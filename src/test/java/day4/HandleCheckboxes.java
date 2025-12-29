package day4;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleCheckboxes {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.navigate().to("https://itera-qa.azurewebsites.net/home/automation");
		driver.manage().window().maximize();
		//driver.findElement(By.cssSelector("#monday")).click();
		List<WebElement> checkboxes=driver.findElements(By.xpath("//input[@class='form-check-input'][@type='checkbox']"));
		System.out.println("Total number of checkboxes:"+checkboxes.size());

		//select all the check boxes
		/*for(int i=0;i<checkboxes.size();i++)
		{
			checkboxes.get(i).click();
		}*/
		/*for(WebElement chkbox:checkboxes)
		{
			chkbox.click();
		}*/
		//select last 2 check boxes
		//total number of check boxes-how many check boxes to be selected
		/*for(int i=5;i<checkboxes.size();i++)
		{
			checkboxes.get(i).click();
		}*/

		//select fist 2 check boxes
		/*for(int i=0;i<2;i++)
		{
			checkboxes.get(i).click();
		}*/
		/*for(int i=0;i<checkboxes.size();i++)
		{
			if(i<2)
			{
				checkboxes.get(i).click();
			}
		}*/
		/*for(int i=0;i<checkboxes.size();i++)
		{
			checkboxes.get(i).click();
		}
		Thread.sleep(4000);
		for(int i=0;i<checkboxes.size();i++)
		{
			checkboxes.get(i).click();
		}*/
		//using normal for loop
		/*for(int i=0;i<3;i++)
		{
			checkboxes.get(i).click();
		}
		for(int i=0;i<checkboxes.size();i++)
		{
			if(checkboxes.get(i).isSelected()) {
				checkboxes.get(i).click();
			}
		}*/
		
		//using advanced for loop
		for(int i=0;i<3;i++)
		{
			checkboxes.get(i).click();
		}

		for(WebElement chkbox:checkboxes)
		{
			if(chkbox.isSelected())
			{
				chkbox.click();
			}
		}
	}
}