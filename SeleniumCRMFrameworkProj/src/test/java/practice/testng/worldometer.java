package practice.testng;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.idealized.Javascript;
import org.openqa.selenium.interactions.Actions;

public class worldometer {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.worldometers.info/world-population/");
		JavascriptExecutor jse=(JavascriptExecutor)driver;
		jse.executeScript("window.scrollTo(0,3000)");
	  List<WebElement> points = driver.findElements(By.xpath("//*[name()='g' and contains(@clip-path,'url(https://www.worldometers.info/world-population/#_ABSTRACT_RENDERER_ID_6)')]/child::*[1]/*"));
		
	  for(WebElement point:points) {
		  Actions a=new Actions(driver);
			a.moveToElement(point).perform();
			
		String text = driver.findElement(By.xpath("//*[name()='g' and @class='google-visualization-tooltip']/child::*[name()='g']/child::*/following-sibling::*")).getText();
		
			System.out.println(text);
		}
	

	}

}
