package Selenium;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;

public class TC22_Properties
{
	public static void main(String[]args) throws IOException, InterruptedException
	{
		Properties prob = new Properties();
		FileInputStream fis = new FileInputStream("C:\\Users\\ICON ALEPHATA\\eclipse-workspace\\Selenium\\Practice_Purpose\\Login.properties.txt");
		prob.load(fis);
		
		String url = prob.getProperty("url");
		String username = prob.getProperty("password");
		String password = prob.getProperty("username");
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get(url);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		String title = driver.getTitle();
		System.out.println("Title is "+title);
		Thread.sleep(2000);
		
		driver.findElement(By.name("username")).sendKeys(username);
		driver.findElement(By.name("password")).sendKeys(password);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		
	}
}
