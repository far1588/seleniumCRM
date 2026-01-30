package practice.testng;

import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Circbuzz {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String playername = sc.nextLine();
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.cricbuzz.com/cricket-stats/icc-rankings/men/batting");
		//player name
		driver.findElement(By.xpath("//a[@class=\"text-hvr-underline text-bold cb-font-16\" and contains(.,'"+playername+"')]"));
		//player country
        driver.findElement(By.xpath("//a[@class=\"text-hvr-underline text-bold cb-font-16\" and contains(.,'"+playername+"')]/following-sibling::div"));
        
	}

}
