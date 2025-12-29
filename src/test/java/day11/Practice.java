package day11;

import java.io.File;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.io.FileHandler;

public class Practice {
	static void driverFunc(WebDriver driver, String URL)
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		driver.navigate().to(URL);
	}

	public static void main(String[] args) throws IOException {
		WebDriver driver=new ChromeDriver();
		
		/*driverFunc(driver,"http://www.deadlinkcity.com/");		
		List<WebElement> list=driver.findElements(By.tagName("a"));
		int brokenlinks=0;
		for(WebElement linkEle:list)
		{
			String hrefAttValue=linkEle.getAttribute("href");
			if(hrefAttValue==null || hrefAttValue.isEmpty())
			{
				continue;
				
			}
			URL linkurl=new URL(hrefAttValue);
			URLConnection conn=(HttpURLConnection)linkurl.openConnection();
			conn.connect();
			if(((HttpURLConnection) conn).getResponseCode()>400)
			{
				System.out.println(hrefAttValue+"   "+"Broken Link..");
				
			}
			else
			{
				System.out.println(hrefAttValue+"   "+"Not a broken link..");
			}
		}
		//System.out.println("No of broken links are "+broken);
		 * */
		 //CaptureScreenshot
		/*driverFunc(driver,"https://www.youtube.com/");
		TakesScreenshot ts=(TakesScreenshot)driver;
		File src=ts.getScreenshotAs(OutputType.FILE);
		File trg=new File("C:\\Eclipse\\seleniumproject\\screenshots\\screenshot.png");
		FileHandler.copy(src, trg);*/
		
		/*driverFunc(driver, "https://www.google.com/");
		WebElement logo=driver.findElement(By.xpath("//img[@alt='Google']"));
		File src=logo.getScreenshotAs(OutputType.FILE);
		File trg=new File("C:\\Eclipse\\seleniumproject\\screenshots\\screenshot.png");
		FileHandler.copy(src, trg);*/
		
		ChromeOptions co=new ChromeOptions();
		co.addArguments("--headless=new");
		driver=new ChromeDriver(co);
		//driverFunc(driver,"https://ui.vision/demo/webtest/frames/");
		driver.get("https://testautomationpractice.blogspot.com/");
		int rows=driver.findElements(By.xpath("//table[@name='BookTable']//tr")).size();
		System.out.println("Number of rows: "+rows);
		
		//Approach2
		//int rows=driver.findElements(By.tagName("tr")).size();
		//System.out.println(rows);
		
		int columns=driver.findElements(By.xpath("//table[@name='BookTable']//th")).size();
		//int columns=driver.findElements(By.tagName("tr")).size();
		System.out.println("Number of columns: "+columns);	
		
	}

}
