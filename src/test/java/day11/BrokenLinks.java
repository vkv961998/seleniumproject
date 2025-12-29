package day11;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrokenLinks {

	public static void main(String[] args) throws IOException {
		WebDriver driver=new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();

		driver.get("http://www.deadlinkcity.com/");

		List<WebElement> links=driver.findElements(By.tagName("a"));
		System.out.println("Total no of links are:"+links.size());
		int noOfBrokenLinks=0;
		for(WebElement element:links) {
			String hrefAttVal=element.getAttribute("href");
			if(hrefAttVal==null || hrefAttVal.isEmpty()) {
				continue;
			}
			try {


				URL linkUrl=new URL(hrefAttVal);
				HttpURLConnection connection=(HttpURLConnection)linkUrl.openConnection();
				connection.connect();
				if(connection.getResponseCode()>=400) {
					System.out.println(hrefAttVal+"=> Broken Link ");
					noOfBrokenLinks++;
				}
				else {
					System.out.println(hrefAttVal+"=> Is not a broken link");
				}
			}
			catch(Exception e) {

			}
		}
		System.out.println("No of broken links are : "+noOfBrokenLinks);
	}

}
