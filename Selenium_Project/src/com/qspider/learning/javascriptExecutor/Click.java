package com.qspider.learning.javascriptExecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Click {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.oracle.com/database/technologies/oracle-database-software-downloads.html");
		
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		WebElement ele = driver.findElement(By.id("db_ee"));
		js.executeScript("arguments[0].scrollIntoView(true);", ele);
		
		WebElement cl = driver.findElement(By.xpath("(//a[text()='ZIP'])[1]"));
		js.executeScript("arguments[0].click();", cl);
		
		WebElement down = driver.findElement(By.xpath("//a[text()='Download LINUX.X64_2326100_db_home.zip']"));
		js.executeScript("arguments[0].click();", down);
		
		Thread.sleep(2000);
		driver.quit();
	}

}
