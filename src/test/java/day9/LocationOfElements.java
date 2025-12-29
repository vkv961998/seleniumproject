package day9;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocationOfElements {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();	

		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
		WebElement logo=driver.findElement(By.xpath("//img[@alt='company-branding']"));
		System.out.println("Before maximizing window: "+logo.getLocation());
		driver.manage().window().maximize();
		Thread.sleep(3000);
		System.out.println("After maximinzing window: "+logo.getLocation());
		driver.manage().window().minimize();
		Thread.sleep(3000);
		System.out.println("After minimizing window: "+logo.getLocation());
		driver.manage().window().fullscreen();
		Thread.sleep(3000);
		System.out.println("After full screen window: "+logo.getLocation());
		Point p=new Point(100,100);
		driver.manage().window().setPosition(p);
		Thread.sleep(3000);
		System.out.println("After setting window 100 * 100: "+logo.getLocation());
		p=new Point(50,50);
		driver.manage().window().setPosition(p);
		Thread.sleep(3000);
		System.out.println("After setting window 50 * 50: "+logo.getLocation());
	}

}
