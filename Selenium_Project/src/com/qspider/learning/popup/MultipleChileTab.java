package com.qspider.learning.popup;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleChileTab {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demoapps.qspiders.com/ui/browser/multipleTabs?sublist=3");
		
		
		String id = driver.getWindowHandle();
		driver.findElement(By.xpath("//button[text()='Shop Now']")).click();
		Set<String> ids = driver.getWindowHandles();
		ids.remove(id);
		for (String string : ids) {
			driver.switchTo().window(string);
			Thread.sleep(2000);
			if (driver.getTitle().contains("Laptop")) {
				break;
			}
			
		}
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[text()='Add to Cart']")).click();
		
	
		
		Thread.sleep(3000);
		driver.quit();
		
		
		
		
		
	}

}
