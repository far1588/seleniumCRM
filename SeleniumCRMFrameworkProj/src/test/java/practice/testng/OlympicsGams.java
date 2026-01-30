package practice.testng;

import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class OlympicsGams {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String playername = sc.nextLine();
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.olympics.com/en/olympic-games/tokyo-2020/results/boxing");
		//player name
		String playerN = driver.findElement(By.xpath("//a[@class=\"sc-883d41bb-3 kQelwB\" and contains(.,'"+playername+"')]")).getText();
		//player country
		String country = driver.findElement(By.xpath("//div[@class=\"sc-883d41bb-2 cdvGcV\" and contains(.,'"+playername+"')]/child::div")).getText();
		//player price
		String price = driver.findElement(By.xpath("//a[@class=\"sc-883d41bb-3 kQelwB\" and contains(.,'"+playername+"')]/ancestor::div[contains(@class,\"sc-883d41bb-0 fJwlqN\")]/child::div[1]/child::div/child::span[2]")).getText();
           System.out.println(playerN);
           System.out.println(country);
           System.out.println(price);
	}

}
