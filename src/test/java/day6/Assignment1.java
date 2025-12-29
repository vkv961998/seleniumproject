package day6;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment1 {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.xpath("//input[@id='Wikipedia1_wikipedia-search-input']")).sendKeys("selenium");
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		List<WebElement> list=driver.findElements(By.xpath("//div[@id='wikipedia-search-result-link']//a[@target='_blank']"));
		for(WebElement link:list)
		{
			link.click();
		}
		Set<String> windowhandles=driver.getWindowHandles();
		for(String window:windowhandles)
		{
			driver.switchTo().window(window);
			String title=driver.getTitle();
			System.out.println("The title of the page is "+title);
		}
		driver.quit();
	}

}
