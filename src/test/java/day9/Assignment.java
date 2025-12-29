package day9;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class Assignment {
	static void driverFun(WebDriver driver, String url)
	{
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();	
		Actions act=new Actions(driver);
		
		//Assignment
		/*driverFun(driver,"https://demo.guru99.com/test/drag_drop.html");

		//Element(BANK) which need to drag.		
		WebElement From1=driver.findElement(By.xpath("//*[@id='credit2']/a"));	

		//Element(DEBIT SIDE) on which need to drop.		
		WebElement To1=driver.findElement(By.xpath("//*[@id='bank']/li"));					

		//Element(SALES) which need to drag.		
		WebElement From2=driver.findElement(By.xpath("//*[@id='credit1']/a"));

		//Element(CREDIT SIDE) on which need to drop.  		
		WebElement To2=driver.findElement(By.xpath("//*[@id='loan']/li"));					

		//Element(500) which need to drag.		
		WebElement From3=driver.findElement(By.xpath("//*[@id='fourth']/a"));					

		//Element(DEBIT SIDE) on which need to drop.		
		WebElement To3=driver.findElement(By.xpath("//*[@id='amt7']/li"));					

		//Element(500) which need to drag.		
		WebElement From4=driver.findElement(By.xpath("//*[@id='fourth']/a"));					

		//Element(CREDIT SIDE) on which need to drop.		
		WebElement To4=driver.findElement(By.xpath("//*[@id='amt8']/li"));	
		act.dragAndDrop(From1, To1).perform();
		act.dragAndDrop(From2, To2).perform();
		act.dragAndDrop(From3, To3).perform();
		act.dragAndDrop(From4, To4).perform();*/
		
		/*//Mouse hover
		driverFun(driver,"https://demo.opencart.com/");
		
		//Element(BANK) which need to drag.		
		//WebElement desktop=driver.findElement(By.xpath("//a[normalize-space()='Desktops']"));
		//WebElement pc=driver.findElement(By.xpath("//a[normalize-space()='PC (0)']"));
		act.moveToElement(driver.findElement(By.xpath("//a[normalize-space()='Components']"))).moveToElement(driver.findElement(By.xpath("//a[normalize-space()='Mice and Trackballs (0)']"))).click().perform();*/
		/*
		///Right click
		driverFun(driver,"http://swisnl.github.io/jQuery-contextMenu/demo.html");
		WebElement rightclick=driver.findElement(By.xpath("//span[@class='context-menu-one btn btn-neutral']"));
		act.contextClick(rightclick).build().perform();
		driver.findElement(By.xpath("//span[text()='Copy']")).click();
		driver.switchTo().alert().accept();
		*/
		
		/*//Double click
		driverFun(driver,"https://www.w3schools.com/tags/tryit.asp?filename=tryhtml5_ev_ondblclick3");
		driver.switchTo().frame("iframeResult");
		WebElement field1=driver.findElement(By.xpath("//input[@id='field1']"));
		WebElement field2=driver.findElement(By.xpath("//input[@id='field2']"));
		WebElement button=driver.findElement(By.xpath("//button[normalize-space()='Copy Text']"));
		field1.clear();
		field1.sendKeys("Welcome");
		act.doubleClick(button).perform();
		String text=field2.getAttribute("value");
		if(text.equals("Welcome"))
		{
			System.out.println("Test passed");
		}
		else
		{
			System.out.println("Test failed");
		}
		*/
		/*driverFun(driver,"https://www.jqueryscript.net/demo/Price-Range-Slider-jQuery-UI/");
		WebElement slider1=driver.findElement(By.xpath("//span[1]"));
		WebElement slider2=driver.findElement(By.xpath("//span[2]"));
		System.out.println("Location of slider1 is "+slider1.getLocation());
		System.out.println("Location of slider2 is "+slider2.getLocation());

		act.dragAndDropBy(slider1, 100, 45).perform();
		act.dragAndDropBy(slider2, 100, 0).perform();
		System.out.println("Location of slider1 is after moving is "+slider1.getLocation());
		System.out.println("Location of slider2 is after moving is "+slider2.getLocation());
		*/
		//Location of elements
		driverFun(driver,"https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		WebElement logo=driver.findElement(By.xpath("//img[@alt='company-branding']"));
		System.out.println("Location after maximizing: "+logo.getLocation());
		driver.manage().window().minimize();
		System.out.println("Location after minimizing: "+logo.getLocation());
		driver.manage().window().fullscreen();
		System.out.println("Location after full screen: "+logo.getLocation());
		Point p=new Point(100,100);
		driver.manage().window().setPosition(p);
		System.out.println("Location after setting window : "+p+logo.getLocation());
		p=new Point(40,60);
		driver.manage().window().setPosition(p);
		System.out.println("Location after setting position: "+p+logo.getLocation());



	}

}
