package locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		Thread.sleep(5000);
		//driver.findElement(By.linkText("Mobiles")).click();
		//driver.findElement(By.id("twotabsearchtextbox")).sendKeys("OnePlus Mobile");
		List<WebElement> images=driver.findElements(By.tagName("img"));
		System.out.println("No of images are "+images.size());
		List<WebElement> links=driver.findElements(By.tagName("a"));
		System.out.println("No of links are "+links.size());

		Thread.sleep(3000);
		//driver.findElement(By.xpath("//div[@class='nav-search-submit nav-sprite']")).click();
		driver.quit();
	}

}
