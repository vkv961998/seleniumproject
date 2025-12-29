package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class ActionsPractice {
	@Test
	void test() throws InterruptedException
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://developer.mozilla.org/en-US/docs/Web/HTML/Element/input/checkbox");
		Actions actions=new Actions(driver);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();

		/*driver.switchTo().frame("frame_handling_multiple_checkboxes");
		WebElement text=driver.findElement(By.xpath("//p[contains(text(),'In this example you will see that we')]"));
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView();", text);
		Thread.sleep(4000);
		actions.doubleClick(text).perform();*/
		Thread.sleep(4000);
		actions.keyDown(Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL).perform();

	}
}
