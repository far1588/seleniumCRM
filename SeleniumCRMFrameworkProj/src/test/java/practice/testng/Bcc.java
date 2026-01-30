package practice.testng;

import java.util.List;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Bcc {

	public static void main(String[] args) {

		Scanner sc=new Scanner(System.in);
//		System.out.println("Enter the player name");
//		String playername = sc.nextLine();
		System.out.println("Enter the sports name");
		String sports=sc.nextLine();
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.bbc.com/sport/olympics/paris-2024/ATHX4X400M/results");
		WebElement dropdown = driver.findElement(By.xpath("//select[@id='discipline-selector']"));
		Select s=new Select(dropdown);
		s.selectByContainsVisibleText(sports);
		System.out.println(s);
		 List<WebElement> countrynames = driver.findElements(By.xpath("//table/tbody/tr/td[2]"));
		 int countrysize = countrynames.size();
		 System.out.println(countrysize );
		 for(WebElement country:countrynames) {
			 String countr = country.getText();
			 System.out.println(countr);
		 }
		 
	}

}
