package practice.testng;

import static org.testng.Assert.assertEquals;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.Window;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;

public class travel {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.phptravels.net");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[@class='nav-link w-100 rounded-5 active waves-effect']")).click();
		//driver.findElement(By.xpath("//span[text()='Flights']")).click();
		//driver.findElement(By.xpath("//button[@class='nav-link w-100 active waves-effect']")).click();
		WebElement from = driver.findElement(By.name("from"));
		from.sendKeys("BLR");
		driver.findElement(By.name("to")).sendKeys("COS");
		driver.findElement(By.name("depart")).click();
		//driver.findElement(By.xpath("(//td[@class='day 'and text()='27'])[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("flights-search")).submit();
		Thread.sleep(5000);
		
		driver.findElement(By.name("onewayStopOptions")).click();
		JavascriptExecutor jse=(JavascriptExecutor)driver;
		jse.executeScript("window.scrollTo(0,1000)");
		Thread.sleep(2000);
		WebElement target = driver.findElement(By.xpath("//input[@id='departure-evening']"));
		Actions a=new Actions(driver);
		a.doubleClick(target).perform();
		////div[@class="col-12 col-md-9 border-end p-2"]
		////li[contains(@class,'flight_list ng-scope')]
		
		// List<WebElement> alllist = driver.findElements(By.xpath("//div[@class='flight']"));
		// List<WebElement> alllist = driver.findElements(By.xpath("li[contains(@class,'flight_list ng-scope')]"));
		List<WebElement> alllist = driver.findElements(By.xpath("//div[@class='col-12 col-md-9 border-end p-2']"));
		 int count = alllist.size();
		 System.out.println(count);
		 for(int i=0;i<=count-1;i++) {
			 String text = alllist.get(i).getText();
			 System.out.println(text);
//		 for(WebElement list:alllist) {
//		String	text1= list.getText();
//		System.out.println(text1);
//		String actual=driver.getTitle();
//		String expected="Flights Result";
//		System.out.println(actual);
//		
//		Assert.assertEquals(actual,expected);
		
//		if(actual.trim().equals(expected))
//		{
//			System.out.println(actual +" Title verified==PASS");
//		}
//		else {
//			System.out.println(actual +" Tile is not verified==FAIL");
//		}
		 }
		
		 driver.quit();
	}

}
