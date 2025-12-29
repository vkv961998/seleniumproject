package practice;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class HandleFrames {
	static int i=1;
	static void TakesScreenshot(WebDriver driver) throws IOException
	{
		
		String path="C:\\Eclipse\\seleniumproject\\src\\test\\java\\practice\\screenshot"+i+".png";
		TakesScreenshot ts=(TakesScreenshot)driver;
		File src=ts.getScreenshotAs(OutputType.FILE);
		File trg=new File(path);
		FileHandler.copy(src, trg);
		i++;
	}
	public static void main(String args[]) throws IOException
	{
		//String path="C:\\Eclipse\\seleniumproject\\src\\test\\java\\practice\\screenshot"+i.toString()+".png";
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.selenium.dev/selenium/docs/api/java/index.html?overview-summary.html");
		driver.manage().window().maximize();
		driver.switchTo().frame("packageListFrame");
		driver.findElement(By.linkText("org.openqa.selenium")).click();
		TakesScreenshot(driver);
		driver.switchTo().defaultContent();
		driver.switchTo().frame("packageFrame");
		driver.findElement(By.xpath("//span[normalize-space()='WebDriver']")).click();
		TakesScreenshot(driver);
		driver.switchTo().defaultContent();

		
		driver.switchTo().frame("classFrame");
		driver.findElement(By.xpath("//div[@class='topNav']//a[normalize-space()='Overview']")).click();
		TakesScreenshot(driver);
		
	}
}
