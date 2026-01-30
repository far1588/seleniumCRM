package practice.testng;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BookMyShow {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new FirefoxDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://in.bookmyshow.com");
		WebElement search = driver.findElement(By.xpath("//img[@alt='BANG']"));
		search.click();
		Thread.sleep(2000);
		 WebElement search1 = driver.findElement(By.xpath("//span[contains(@class,'koYQuW')]"));
		
		search1.click();
//		WebElement search2 = driver.findElement(By.xpath("//input[contains(@class,'dqucKB')]"));
//		Thread.sleep(2000);
//		search2.sendKeys("Final Destination Bloodlines");
//		Thread.sleep(1000);
//		search2.click();

		JavascriptExecutor jse=(JavascriptExecutor)driver;
		jse.executeScript(document.getElementByClass="bwc__sc-1iyhybo-6 dqucKB",value="")
	}

}
