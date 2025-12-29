package day7;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TablesPractice {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();

		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		int rows=driver.findElements(By.xpath("//table[@name='BookTable']//tr")).size();
		System.out.println("No of rows: "+rows);
		
		//Approach2
		//int rows=driver.findElements(By.tagName("tr")).size();
		//System.out.println(rows);
		int columns=driver.findElements(By.xpath("//table[@name='BookTable']//th")).size();
		System.out.println("No of columns: "+columns);
		Thread.sleep(3000);
		for(int i=2;i<=rows;i++)
		{
			for(int j=1;j<=columns;j++)
			{
				String value=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+i+"]//td["+j+"]")).getText();
				System.out.print(value+"\t");
			}
			System.out.println();
		}
		for(int i=2;i<=rows;i++)
		{
			String author=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+i+"]//td[2]")).getText();
			if(author.equals("Mukesh"))
			{
				String bookname=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+i+"]//td[1]")).getText();
				System.out.println(author +" "+bookname);
			}
		}
		driver.quit();
	}

}
